package com.parser_app.demo.parser.Ericsson;

import com.parser_app.demo.models.ericsson.*;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

@Component
public class EricssonTXTParser {

    public List<String> readFile(String path) {
        try {
            return Files.readAllLines(Path.of(path))
                    .stream()
                    .map(String::trim)
                    .filter(line -> !line.isBlank())
                    .filter(line -> line.startsWith("FDN"))
                    .toList();
        } catch (IOException e) {
            throw new RuntimeException("Error reading file " + path, e);
        }
    }

    private String getValue(String text, String key) {
        int index = text.indexOf(key + "=");
        if (index == -1) return null;
        int start = index + key.length() + 1;
        int end = text.indexOf(",", start);
        return (end == -1) ? text.substring(start) : text.substring(start, end);
    }

    public Cell2G parse2G(String line) {
        String fdn = line.substring(line.indexOf(":") + 1).trim();
        String cellId = getValue(fdn, "GeranCell");
        String siteName = getValue(fdn, "MeContext");

        Cell2G cell2G = new Cell2G();
        cell2G.setCellId(cellId);
        cell2G.setSiteName(siteName);
        cell2G.setTechnology(Technology._2G);
        return cell2G;
    }

    public Cell4G parse4G(String line) {
        String fdn = line.substring(line.indexOf(":") + 1).trim();
        String cellIdFDD = getValue(fdn, "EUtranCellFDD");
        String cellIdTDD = getValue(fdn, "EUtranCellTDD");
        String siteName = getValue(fdn, "MeContext");

        Cell4G cell4G = new Cell4G();
        cell4G.setCellId(cellIdFDD != null ? cellIdFDD : cellIdTDD);
        cell4G.setSiteName(siteName);
        cell4G.setTechnology(Technology._4G);


        return cell4G;
    }

}

