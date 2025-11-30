package com.parser_app.demo.parser.Huawei;

import com.parser_app.demo.dtos.ExcelFileData;
import com.parser_app.demo.dtos.HuaweiGSMCellDTO;
import com.parser_app.demo.dtos.HuaweiLTECellDTO;
import com.parser_app.demo.mapper.HuaweiGSMCellMapper;
import com.parser_app.demo.mapper.HuaweiLTECellMapper;
import com.parser_app.demo.models.huawei.HuaweiGSMCell;
import com.parser_app.demo.models.huawei.HuaweiLTECell;
import com.parser_app.demo.repository.HuaweiGSMCellRepo;
import com.parser_app.demo.repository.HuaweiLTECellRepo;
import com.parser_app.demo.utility.DataConversionUtility;
import lombok.RequiredArgsConstructor;
import org.apache.poi.ss.usermodel.*;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class ExcelParserService {

    private final HuaweiGSMCellRepo huaweiGSMCellRepo;
    private final HuaweiLTECellRepo huaweiLTECellRepo;
    private final HuaweiGSMCellMapper huaweiGSMCellMapper;
    private final HuaweiLTECellMapper huaweiLTECellMapper;
   // private final JdbcTemplate jdbcTemplate;
    private final FileReading fileReading;


    public void processTheFile() throws IOException {
        List<ExcelFileData> excelFileData = fileReading.readExcelFiles("huawei");

        for(ExcelFileData data: excelFileData){
            String fileName = data.getFileName();
            Sheet sheet = data.getSheet();

            if(fileName.equals("Report_GSM_Cell_2G.xlsm")){
                  parseAndSaveGSMCellData(sheet);
            }else if(fileName.equals("Report_LTE_Cell_4G.xlsm")){
                parseAndSaveLTECellData(sheet);
            }
        }

    }

    private String parseAndSaveLTECellData(Sheet sheet) {
        List<HuaweiLTECell> huaweiLTECellList = new ArrayList<>();
        int count = 0;

        Row headerRow = sheet.getRow(0);
        //take the header row and return column name to column index
        Map<String, Integer> indexMap = DataConversionUtility.getColumnIndexMap(headerRow);

        for(Row row: sheet){
            if(row.getRowNum() == 0) continue; //to skip column names

            HuaweiLTECellDTO huaweiLTECellDTO = huaweiLTECellMapper.mapRowToDTO(row, indexMap);

            huaweiLTECellList.add(huaweiLTECellMapper.mapDTOToEntity(huaweiLTECellDTO));

            if(huaweiLTECellList.size() >= 1000){
                huaweiLTECellRepo.saveAll(huaweiLTECellList);
                huaweiLTECellList.clear();
            }
            count++;
        }

        if(!huaweiLTECellList.isEmpty()){
            huaweiLTECellRepo.saveAll(huaweiLTECellList);
        }


        System.out.println("Processed " + count + " huawei LTE cells");

        return "Processed " + count + " huawei LTE cells";

    }

    private String parseAndSaveGSMCellData(Sheet sheet) {

        List<HuaweiGSMCell> huaweiGSMCellList = new ArrayList<>();
        int count = 0;

        for(Row row: sheet){
            if(row.getRowNum() == 0) continue;

            HuaweiGSMCellDTO huaweiGSMCellDTO = huaweiGSMCellMapper.mapRowToDTO(row);

            huaweiGSMCellList.add(huaweiGSMCellMapper.mapDTOToEntity(huaweiGSMCellDTO));

            if(huaweiGSMCellList.size() >= 1000){
                huaweiGSMCellRepo.saveAll(huaweiGSMCellList);
                huaweiGSMCellList.clear();
            }

            count++;
        }

        if(!huaweiGSMCellList.isEmpty()){
            huaweiGSMCellRepo.saveAll(huaweiGSMCellList);
        }

        System.out.println("Processed " + count + " huawei GSM cells");

      return "Processed " + count + " huawei GSM cells";
    }

}
