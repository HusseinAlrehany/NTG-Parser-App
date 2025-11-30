package com.parser_app.demo.utility;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DataConversionUtility {


    public static List<Path> getFileNames(String folderPath) throws IOException {

        try(var stream = Files.list(Paths.get(folderPath))){

            return stream.filter(Files::isRegularFile).toList();
        }
    }


    //extract integers from strings
    public static Integer parseIntegerValues(String value){

        if(value == null || value.trim().isEmpty()){
            return 0;
        }

        String trimmedValue = value.trim();

        try{
            return (int) Double.parseDouble(trimmedValue);

        }catch(NumberFormatException nfe){
            return 0;
        }

    }

    //trimming string values
    public static String trimStrings(String value){

        return value == null ? null : value.trim();
    }

    //convert strings to Enum constant
    public static <T extends Enum<T>> T parseEnumValues(Class<T> enumType, String value){

        if(value == null){
            return null;
        }

        String trimmedValue = value.trim();
        if(trimmedValue.isEmpty()){
            return null;
        }

        try{
           return Enum.valueOf(enumType, trimmedValue.toUpperCase());
        }catch(IllegalArgumentException iae){

            return null;
        }

    }


   //get the cell value by column name using indexMap
   public static String getCellValue(Row row, Map<String, Integer> indexMap, String columnName){
        //get the index from the column name
        Integer colIndex = indexMap.get(columnName);
        if(colIndex == null){
            return "";
        }
        //get the cell from column index(the value)
        Cell cell = row.getCell(colIndex);

        return cell == null ? "" : new DataFormatter().formatCellValue(cell);
   }


    //takes the header row (first row in excel sheeet) that contains the column names
    //then return map of column names to column index to avoid hard code indexes
    public static Map<String, Integer> getColumnIndexMap(Row headerRow){
        Map<String, Integer> mappedColumns = new HashMap<>();

        for(Cell cell: headerRow){
            String header = cell.getStringCellValue().trim();
            mappedColumns.put(header,cell.getColumnIndex());
        }

        return mappedColumns;
    }








}
