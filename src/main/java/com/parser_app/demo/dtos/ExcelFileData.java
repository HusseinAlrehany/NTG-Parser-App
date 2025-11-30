package com.parser_app.demo.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.apache.poi.ss.usermodel.Sheet;

@Data
@AllArgsConstructor
public class ExcelFileData {

    private Sheet sheet;
    private String fileName;
}
