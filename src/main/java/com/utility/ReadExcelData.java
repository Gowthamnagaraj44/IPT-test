package com.utility;

import java.io.File;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.streaming.SXSSFWorkbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadExcelData {

	public static void readParticularData() {
		
		try {
			File file = new File("C:\\Users\\GOWTHAM\\Downloads\\DataDriven_IPT.xlsx");
			
			Workbook book = new XSSFWorkbook(file);
			Sheet sheet=book.getSheet("Sheet1");
			Row row = sheet.getRow(3);
			Cell cell = row.getCell(0);
			 
			// convert into string into data format
			DataFormatter df = new DataFormatter();
			String formatCellValue = df.formatCellValue(cell);
			System.out.println(formatCellValue);
		    
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	public static void main(String[] args) {
		readParticularData();
		
	}
}
