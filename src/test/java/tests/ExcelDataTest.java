package tests;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import java.io.FileInputStream;

public class ExcelDataTest {
	public static Object[][] getTestData(String excelPath, String sheetName)throws Exception{
		FileInputStream fis = new FileInputStream(excelPath);
		Workbook workbook = new XSSFWorkbook(fis);
		Sheet sheet = workbook.getSheet(sheetName);
		int rowCount = sheet.getPhysicalNumberOfRows()-1;
		int colCount = sheet.getRow(0).getPhysicalNumberOfCells();
		Object[][] data = new Object[rowCount][colCount];
		
		for(int i=1; i<=rowCount; i++) {
			Row row = sheet.getRow(i);
			for(int j=0; j<colCount; j++) {
				data[i-1][j]=row.getCell(j).getStringCellValue();
			}
		}
		workbook.close();
		return data;
	}
}
