package com.parser_app.demo.runners;

import com.parser_app.demo.models.ericsson.Cell2G;
import com.parser_app.demo.models.ericsson.Cell4G;
import com.parser_app.demo.parser.Ericsson.EricssonTXTParser;
import com.parser_app.demo.repository.EricssonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.Stream;

@Component
public class EricssonTXTRunner implements CommandLineRunner {

    @Autowired
    private EricssonTXTParser parser;
    @Autowired
    private EricssonRepository ericssonRepository;
    @Value("${ericsson.report.directory}")
    private String huaweiDirectory;

    @Override
    public void run(String... args) throws IOException {

       try(Stream<Path> pathStream = Files.list(Path.of(huaweiDirectory))){

                 pathStream.filter(path-> path.toString().endsWith(".txt"))
                   .forEach(this::parseFile);
       }

    }

    private void parseFile(Path filePath) {

        System.out.println("Parsing File: " + filePath);
        String fileName = filePath.getFileName().toString();

        List<String> lines = parser.readFile(filePath.toString());


        if (fileName.contains("2G")) {
            List<Cell2G> cells = lines.stream()
                    .map(parser::parse2G)
                    .toList();

            System.out.println("Total 2G parsed = " + cells.size());
            ericssonRepository.saveAll(cells);
            System.out.println("Total 2G saved = " + cells.size());


        }

        else if (fileName.contains("4G")) {
            List<Cell4G> cells = lines.stream()
                    .map(parser::parse4G)
                    .toList();
           // cells.forEach(System.out::println);
            System.out.println("Total 4G parsed = " + cells.size());
            ericssonRepository.saveAll(cells);
            System.out.println("Total 4G saved = " + cells.size());
        }
    }
}
