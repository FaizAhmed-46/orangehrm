package com.utils;

import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelReader {

	public static String getCellData(String filename,String sheetname,int rowNum,int colNum) {
		try {
			FileInputStream file = new FileInputStream(filename);
			Workbook workbook = new XSSFWorkbook(file);
			Sheet sheet = workbook.getSheet(sheetname);
			Row row = sheet.getRow(rowNum);
			Cell cell = row.getCell(colNum);
			
			String cellData = cell.getStringCellValue();
			workbook.close();
			file.close();
			return cellData;
		}
		catch(Exception e) {
			throw new RuntimeException("Error in excel sheet "+e.getMessage());
		}
		
	}
}
