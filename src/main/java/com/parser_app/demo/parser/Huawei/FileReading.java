package com.parser_app.demo.parser.Huawei;

import com.parser_app.demo.dtos.ExcelFileData;
import com.parser_app.demo.utility.DataConversionUtility;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.io.FileInputStream;
import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

@Component
public class FileReading {


    @Value("${huawei.report.directory}")
    private String huaweiDirectory;

    public List<ExcelFileData> readExcelFiles(String vendorName) throws IOException{

        List<Path> files = DataConversionUtility.getFileNames(huaweiDirectory);
        List<ExcelFileData> excelFiles = new ArrayList<>();

        for(Path file: files){

            String fileName = file.getFileName().toString();

            try(FileInputStream fileInputStream = new FileInputStream(file.toFile())){

                Workbook workbook = WorkbookFactory.create(fileInputStream);
                //return the sheeet
                Sheet sheet = workbook.getSheetAt(0);
                excelFiles.add(new ExcelFileData(sheet, fileName));

            }
        }

        return excelFiles;
    }



}
