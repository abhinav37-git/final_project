package tests;

import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelDataTest {
	public static Object[][] getTestData(String excelPath, String sheetName)throws Exception{
		FileInputStream fis = new FileInputStream(excelPath);
		Workbook workbook = new XSSFWorkbook(fis);
		Sheet sheet = workbook.getSheet(sheetName);
		int totalRows = sheet.getPhysicalNumberOfRows();
		
		// First pass: count valid rows (non-empty username and password)
		int validRowCount = 0;
		for(int i=1; i<totalRows; i++) {
			Row row = sheet.getRow(i);
			if (row != null) {
				String username = getCellValueAsString(row.getCell(0));
				String password = getCellValueAsString(row.getCell(1));
				if (!username.trim().isEmpty() && !password.trim().isEmpty()) {
					validRowCount++;
				}
			}
		}
		
		// Second pass: create array with only valid rows
		Object[][] data = new Object[validRowCount][2];
		int dataIndex = 0;
		for(int i=1; i<totalRows; i++) {
			Row row = sheet.getRow(i);
			if (row != null) {
				String username = getCellValueAsString(row.getCell(0));
				String password = getCellValueAsString(row.getCell(1));
				if (!username.trim().isEmpty() && !password.trim().isEmpty()) {
					data[dataIndex][0] = username;
					data[dataIndex][1] = password;
					dataIndex++;
				}
			}
		}
		
		workbook.close();
		return data;
	}
	
	private static String getCellValueAsString(Cell cell) {
		if (cell == null) {
			return "";
		}
		switch (cell.getCellType()) {
			case STRING:
				return cell.getStringCellValue();
			case NUMERIC:
				return String.valueOf((int)cell.getNumericCellValue());
			case BLANK:
				return "";
			default:
				return cell.toString();
		}
	}
}
