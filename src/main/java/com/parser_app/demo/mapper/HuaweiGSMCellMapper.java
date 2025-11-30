package com.parser_app.demo.mapper;

import com.parser_app.demo.dtos.HuaweiGSMCellDTO;
import com.parser_app.demo.models.huawei.ActivityStatus;
import com.parser_app.demo.models.huawei.BulkStatus;
import com.parser_app.demo.models.huawei.HuaweiGSMCell;
import com.parser_app.demo.utility.DataConversionUtility;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.springframework.stereotype.Component;

@Component
public class HuaweiGSMCellMapper {

    private final DataFormatter dataFormatter = new DataFormatter();

    //mapping the excel sheet rows into DTO
    //all dto fields are strings
    public HuaweiGSMCellDTO mapRowToDTO(Row row) {

        HuaweiGSMCellDTO huaweiGSMCellDTO = new HuaweiGSMCellDTO();

        huaweiGSMCellDTO.setNeName(dataFormatter.formatCellValue(row.getCell(0)));
        huaweiGSMCellDTO.setSiteIndex(dataFormatter.formatCellValue(row.getCell(1)));
        huaweiGSMCellDTO.setSiteName(dataFormatter.formatCellValue(row.getCell(2)));
        huaweiGSMCellDTO.setCellIndex(dataFormatter.formatCellValue(row.getCell(3)));
        huaweiGSMCellDTO.setCellName(dataFormatter.formatCellValue(row.getCell(4)));
        huaweiGSMCellDTO.setActivityStatus(dataFormatter.formatCellValue(row.getCell(5)));
        huaweiGSMCellDTO.setCI(dataFormatter.formatCellValue(row.getCell(6)));
        huaweiGSMCellDTO.setBaseI(dataFormatter.formatCellValue(row.getCell(7)));
        huaweiGSMCellDTO.setNI(dataFormatter.formatCellValue(row.getCell(8)));
        huaweiGSMCellDTO.setBcchno(dataFormatter.formatCellValue(row.getCell(9)));
        huaweiGSMCellDTO.setFrqSeg(dataFormatter.formatCellValue(row.getCell(10)));
        huaweiGSMCellDTO.setBulkStatus(dataFormatter.formatCellValue(row.getCell(11)));
        huaweiGSMCellDTO.setHopHSN(dataFormatter.formatCellValue(row.getCell(12)));
        huaweiGSMCellDTO.setHopTSC(dataFormatter.formatCellValue(row.getCell(13)));
        huaweiGSMCellDTO.setHopIndex(dataFormatter.formatCellValue(row.getCell(14)));
        huaweiGSMCellDTO.setLac(dataFormatter.formatCellValue(row.getCell(15)));
        return huaweiGSMCellDTO;
    }


    //convert dto to entity with validation
    public HuaweiGSMCell mapDTOToEntity(HuaweiGSMCellDTO dto){

        HuaweiGSMCell entity = new HuaweiGSMCell();

        entity.setCI(DataConversionUtility.parseIntegerValues(dto.getCI()));
        entity.setLac(DataConversionUtility.parseIntegerValues(dto.getLac()));
        entity.setBcchno(DataConversionUtility.parseIntegerValues(dto.getBcchno()));
        entity.setHopHSN(DataConversionUtility.parseIntegerValues(dto.getHopHSN()));
        entity.setHopTSC(DataConversionUtility.parseIntegerValues(dto.getHopTSC()));
        entity.setHopIndex(DataConversionUtility.parseIntegerValues(dto.getHopIndex()));
        entity.setNI(DataConversionUtility.parseIntegerValues(dto.getNI()));

        entity.setBaseI(DataConversionUtility.parseIntegerValues(dto.getBaseI()));
        entity.setCellName(DataConversionUtility.trimStrings(dto.getCellName()));
        entity.setCellIndex(DataConversionUtility.trimStrings(dto.getCellIndex()));
        entity.setFrqSeg(DataConversionUtility.trimStrings(dto.getFrqSeg()));
        entity.setSiteIndex(DataConversionUtility.trimStrings(dto.getSiteIndex()));
        entity.setNeName(DataConversionUtility.trimStrings(dto.getCellName()));
        entity.setSiteName(DataConversionUtility.trimStrings(dto.getSiteName()));

        entity.setBulkStatus(DataConversionUtility.parseEnumValues(BulkStatus.class, dto.getBulkStatus()));
        entity.setActivityStatus(DataConversionUtility.parseEnumValues(ActivityStatus.class, dto.getActivityStatus()));


        return entity;

    }

}
