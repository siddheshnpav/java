package com.java.ExcelOperations;

import java.io.File;
import java.io.FileInputStream;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class ReadExcel {

    @DataProvider(name = "excelData")
    Object[][] testXLSRead() throws Exception {

        File file = new File(".\\src\\resourses\\users.xlsx");

        FileInputStream fis = new FileInputStream(file);

        XSSFWorkbook workbook = new XSSFWorkbook(fis);

        XSSFSheet sheet = workbook.getSheet("Users");

        int rowCount = sheet.getLastRowNum();
        int colCount = sheet.getRow(0).getLastCellNum();

        System.out.println("Row Count:" + rowCount + "  Col Count: " + colCount);
        Object[][] data = new Object[rowCount][colCount];
        for (int i = 0; i < rowCount; i++) {
            Row row = sheet.getRow(i + 1);
            for (int j = 0; j < colCount; j++) {
                if (row != null) {
                Cell cell = row.getCell(j);
                if (cell != null) {
                    switch (cell.getCellType()) {
                        case STRING:
                            data[i][j] = cell.getStringCellValue();
                            break;
                        case NUMERIC:
                            data[i][j] = cell.getNumericCellValue();
                            break;
                        case BOOLEAN:
                            data[i][j] = cell.getBooleanCellValue();
                            break;
                        default:
                            data[i][j] = cell.getStringCellValue();
                            break;
                    }
                }
                } else {
                   data[i][j] = null; // Handle empty cells
                }
            }
        }

        workbook.close();
        fis.close();
        return data;
    }

    @Test(dataProvider = "excelData" ,threadPoolSize = 5)
    void printData(String username , String password){

        System.out.println(username+"---->"+password);
    }
}
