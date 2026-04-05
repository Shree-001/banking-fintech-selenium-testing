package com.banking.utils;

import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.IOException;

public class ExcelUtils {
    private String filePath;
    private String sheetName;

    public ExcelUtils(String filePath, String sheetName) {
        this.filePath = filePath;
        this.sheetName = sheetName;
    }

    public Object[][] getTestData() {
        Workbook workbook = null;
        Object[][] data = null;
        try {
            FileInputStream fis = new FileInputStream(filePath);
            workbook = new XSSFWorkbook(fis);
            Sheet sheet = workbook.getSheet(sheetName);
            
            if (sheet == null) {
                throw new RuntimeException("Sheet " + sheetName + " not found in " + filePath);
            }

            int rowCount = sheet.getLastRowNum();
            int colCount = sheet.getRow(0).getLastCellNum();

            data = new Object[rowCount][colCount];

            for (int i = 0; i < rowCount; i++) {
                for (int j = 0; j < colCount; j++) {
                    var cell = sheet.getRow(i + 1).getCell(j);
                    if (cell == null) {
                        data[i][j] = "";
                        continue;
                    }
                    
                    CellType type = cell.getCellType();
                    if (type == CellType.FORMULA) {
                        type = cell.getCachedFormulaResultType();
                    }
                    
                    switch (type) {
                        case STRING:
                            data[i][j] = cell.getStringCellValue();
                            break;
                        case NUMERIC:
                            data[i][j] = String.valueOf(cell.getNumericCellValue());
                            break;
                        case BOOLEAN:
                            data[i][j] = String.valueOf(cell.getBooleanCellValue());
                            break;
                        default:
                            data[i][j] = "";
                    }
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            if (workbook != null) {
                try {
                    workbook.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
        return data;
    }
}
