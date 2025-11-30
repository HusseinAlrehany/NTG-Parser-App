package com.parser_app.demo.runners;

import com.parser_app.demo.parser.Huawei.ExcelParserService;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ExcelRunner implements CommandLineRunner {

    private final ExcelParserService excelParserService;
    @Override
    public void run(String... args) throws Exception {
       excelParserService.processTheFile();
    }
}
