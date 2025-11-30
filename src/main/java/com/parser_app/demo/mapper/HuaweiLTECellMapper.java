package com.parser_app.demo.mapper;

import com.parser_app.demo.dtos.HuaweiLTECellDTO;
import com.parser_app.demo.models.huawei.HuaweiLTECell;
import com.parser_app.demo.utility.DataConversionUtility;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class HuaweiLTECellMapper {

    private final DataFormatter huaweiLTECellDTO = new DataFormatter();

    //passing a row comparing to indexedMap(contains extracted column names to it's indexes)
    public HuaweiLTECellDTO mapRowToDTO(Row row, Map<String,Integer> indexMap){

        HuaweiLTECellDTO huaweiLTECellDTO = new HuaweiLTECellDTO();


        huaweiLTECellDTO.setNeName(DataConversionUtility.getCellValue(row, indexMap, "NE Name"));
        huaweiLTECellDTO.setNeType(DataConversionUtility.getCellValue(row, indexMap, "NE Type"));
        huaweiLTECellDTO.setIpAddress1(DataConversionUtility.getCellValue(row, indexMap, "IP Address 1"));
        huaweiLTECellDTO.setIpAddress2(DataConversionUtility.getCellValue(row, indexMap, "IP Address 2"));
        huaweiLTECellDTO.setVersion(DataConversionUtility.getCellValue(row, indexMap, "Version"));
        huaweiLTECellDTO.setMedPartition(DataConversionUtility.getCellValue(row, indexMap, "Med Partition"));
        huaweiLTECellDTO.setSubareaIp(DataConversionUtility.getCellValue(row, indexMap, "Subarea IP"));
        huaweiLTECellDTO.setTimeZone(DataConversionUtility.getCellValue(row, indexMap, "Time Zone"));
        huaweiLTECellDTO.setPhysicalLocation(DataConversionUtility.getCellValue(row, indexMap, "Physical Location"));
        huaweiLTECellDTO.setDescription(DataConversionUtility.getCellValue(row, indexMap, "Description"));
        huaweiLTECellDTO.setDistrict(DataConversionUtility.getCellValue(row, indexMap, "District"));
        huaweiLTECellDTO.setLongitude(DataConversionUtility.getCellValue(row, indexMap, "Longitude"));
        huaweiLTECellDTO.setLatitude(DataConversionUtility.getCellValue(row, indexMap, "Latitude"));
        huaweiLTECellDTO.setCapacity(DataConversionUtility.getCellValue(row, indexMap, "Capacity"));
        huaweiLTECellDTO.setMaintenanceRegion(DataConversionUtility.getCellValue(row, indexMap, "Maintenance Region"));
        huaweiLTECellDTO.setNeConnectionStatus(DataConversionUtility.getCellValue(row, indexMap, "NE Connection Status"));
        huaweiLTECellDTO.setBaseStationRat(DataConversionUtility.getCellValue(row, indexMap, "Base Station RAT"));
        huaweiLTECellDTO.setBaseStationId(DataConversionUtility.getCellValue(row, indexMap, "Base Station ID"));
        huaweiLTECellDTO.setBaseStationRnc(DataConversionUtility.getCellValue(row, indexMap, "Base Station RNC"));
        huaweiLTECellDTO.setHomeSubnet(DataConversionUtility.getCellValue(row, indexMap, "Home Subnet"));
        huaweiLTECellDTO.setProductType(DataConversionUtility.getCellValue(row, indexMap, "Product Type"));
        huaweiLTECellDTO.setNeMaintenanceMode(DataConversionUtility.getCellValue(row, indexMap, "NE Maintenance Mode"));
        huaweiLTECellDTO.setCreationTime(DataConversionUtility.getCellValue(row, indexMap, "Creation Time"));
        huaweiLTECellDTO.setConnectionTime(DataConversionUtility.getCellValue(row, indexMap, "Connection Time"));
        huaweiLTECellDTO.setPasswordModifiedOn(DataConversionUtility.getCellValue(row, indexMap, "Password Modified On"));
        huaweiLTECellDTO.setSctpLinkStatus(DataConversionUtility.getCellValue(row, indexMap, "SCTP Link Status"));
        huaweiLTECellDTO.setSctpLinkStatusReportingTime(DataConversionUtility.getCellValue(row, indexMap, "SCTP Link Status Reporting Time"));
        huaweiLTECellDTO.setVendor(DataConversionUtility.getCellValue(row, indexMap, "Vendor"));

        return huaweiLTECellDTO;

    }


    public HuaweiLTECell mapDTOToEntity(HuaweiLTECellDTO dto){

        HuaweiLTECell entity = new HuaweiLTECell();

        entity.setNeName(DataConversionUtility.trimStrings(dto.getNeName()));
        entity.setNeType(DataConversionUtility.trimStrings(dto.getNeType()));
        entity.setIpAddress1(DataConversionUtility.trimStrings(dto.getIpAddress1()));
        entity.setIpAddress2(DataConversionUtility.trimStrings(dto.getIpAddress2()));
        entity.setVersion(DataConversionUtility.trimStrings(dto.getVersion()));
        entity.setMedPartition(DataConversionUtility.trimStrings(dto.getMedPartition()));
        entity.setSubareaIp(DataConversionUtility.trimStrings(dto.getSubareaIp()));
        entity.setTimeZone(DataConversionUtility.trimStrings(dto.getTimeZone()));
        entity.setPhysicalLocation(DataConversionUtility.trimStrings(dto.getPhysicalLocation()));
        entity.setDescription(DataConversionUtility.trimStrings(dto.getDescription()));
        entity.setDistrict(DataConversionUtility.trimStrings(dto.getDistrict()));
        entity.setLongitude(DataConversionUtility.trimStrings(dto.getLongitude()));
        entity.setLatitude(DataConversionUtility.trimStrings(dto.getLatitude()));
        entity.setCapacity(DataConversionUtility.trimStrings(dto.getCapacity()));
        entity.setMaintenanceRegion(DataConversionUtility.trimStrings(dto.getMaintenanceRegion()));
        entity.setNeConnectionStatus(DataConversionUtility.trimStrings(dto.getNeConnectionStatus()));
        entity.setBaseStationRat(DataConversionUtility.trimStrings(dto.getBaseStationRat()));
        entity.setBaseStationId(DataConversionUtility.trimStrings(dto.getBaseStationId()));
        entity.setBaseStationRnc(DataConversionUtility.trimStrings(dto.getBaseStationRnc()));
        entity.setHomeSubnet(DataConversionUtility.trimStrings(dto.getHomeSubnet()));
        entity.setProductType(DataConversionUtility.trimStrings(dto.getProductType()));
        entity.setNeMaintenanceMode(DataConversionUtility.trimStrings(dto.getNeMaintenanceMode()));
        entity.setCreationTime(DataConversionUtility.trimStrings(dto.getCreationTime()));
        entity.setConnectionTime(DataConversionUtility.trimStrings(dto.getConnectionTime()));
        entity.setPasswordModifiedOn(DataConversionUtility.trimStrings(dto.getPasswordModifiedOn()));
        entity.setSctpLinkStatus(DataConversionUtility.trimStrings(dto.getSctpLinkStatus()));
        entity.setSctpLinkStatusReportingTime(DataConversionUtility.trimStrings(dto.getSctpLinkStatusReportingTime()));
        entity.setVendor(DataConversionUtility.trimStrings(dto.getVendor()));

      return entity;

    }





}
