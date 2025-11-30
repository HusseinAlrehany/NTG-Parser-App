package com.parser_app.demo.runners;
import com.parser_app.demo.models.ericsson.EricssonCell;
import com.parser_app.demo.parser.Ericsson.Ericsson2GParser;
import com.parser_app.demo.parser.Ericsson.Ericsson4GParser;
import com.parser_app.demo.parser.Ericsson.Ericsson5GParser;
import com.parser_app.demo.parser.Ericsson.EricssonXMLBaseParser;
import com.parser_app.demo.repository.EricssonRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.Stream;

@Component
@RequiredArgsConstructor
public class EricssonXMLRunner implements CommandLineRunner{
        private final Ericsson2GParser ericsson2GParser;
        private final Ericsson4GParser ericsson4GParser;
        private final Ericsson5GParser ericsson5GParser;
        private final EricssonRepository ericssonRepository;
        @Value("${ericsson.report.directory}")
        private String huaweiDirectory;

    @Override
        public void run(String... args) throws Exception {

        try (Stream<Path> pathStream = Files.list(Path.of(huaweiDirectory))){

            pathStream.filter(path-> path.toString().endsWith(".xml"))
                    .forEach(this::parseAndSaveFile);

        }

        }

    private void parseAndSaveFile(Path filePath) {
        File file = filePath.toFile();
        String fileName = file.getName();

        EricssonXMLBaseParser<? extends EricssonCell> ericssonXMLBaseParser = getParserForFile(fileName);
        if(ericssonXMLBaseParser == null){
            return;
        }

              try{
                  List<? extends EricssonCell> parsedCells= ericssonXMLBaseParser.parse(file);

                  ericssonRepository.saveAll(parsedCells);
                  System.out.println("XML PARSED CELL " + parsedCells.size());

              }catch(Exception ex){

                  System.err.println("Failed to parse or save file: " + fileName);
                  ex.printStackTrace();

              }
    }

    private EricssonXMLBaseParser<? extends EricssonCell> getParserForFile(String fileName) {

        String name = fileName.toUpperCase();
        if(name.contains("2G")) return ericsson2GParser;
        if(name.contains("4G")) return ericsson4GParser;
        if(name.contains("5G")) return ericsson5GParser;

        throw new RuntimeException("No File Named " + fileName + "Founded");
    }
}
