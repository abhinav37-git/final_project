package tests;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class SimpleExcelReader {
    
    // Simple method to read login data from Excel
    public static Object[][] readLoginData() {
        try {
            // Open the Excel file
            FileInputStream file = new FileInputStream("src/test/resources/testdata.xlsx");
            Workbook workbook = new XSSFWorkbook(file);
            Sheet sheet = workbook.getSheet("LoginData");
            
            // Count rows (skip header row)
            int rowCount = sheet.getPhysicalNumberOfRows() - 1;
            Object[][] data = new Object[rowCount][2];
            
            // Read data starting from row 1 (skip header)
            for (int i = 1; i <= rowCount; i++) {
                Row row = sheet.getRow(i);
                if (row != null) {
                    // Read username from first column
                    String username = getCellValue(row.getCell(0));
                    // Read password from second column  
                    String password = getCellValue(row.getCell(1));
                    
                    // Only add if both username and password are not empty
                    if (!username.isEmpty() && !password.isEmpty()) {
                        data[i-1][0] = username;
                        data[i-1][1] = password;
                    }
                }
            }
            
            workbook.close();
            file.close();
            return data;
            
        } catch (IOException e) {
            System.out.println("Error reading Excel file: " + e.getMessage());
            return new Object[0][0];
        }
    }
    
    // Helper method to get cell value as string
    private static String getCellValue(Cell cell) {
        if (cell == null) {
            return "";
        }
        
        switch (cell.getCellType()) {
            case STRING:
                return cell.getStringCellValue();
            case NUMERIC:
                return String.valueOf((int) cell.getNumericCellValue());
            case BLANK:
                return "";
            default:
                return cell.toString();
        }
    }
}
