package com.vtiger.generic.excelutility;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtility {
	/*
	 * This is the first step of the framework, which is to read data from Excel
	 * file.
	 */
	// This method reads data from Excel sheet based on Row and Column Indices
	public String getDataFromExcel(String sheetName, int rowNum, int cellNum) throws IOException {
		String objPath = "./src/test/resources/testScriptData.xlsx";
		FileInputStream fis = new FileInputStream(objPath);

		Workbook wb = WorkbookFactory.create(fis);

		if (wb.getSheet(sheetName) == null) {
			throw new RuntimeException("Sheet not found: " + sheetName);
		}

		Cell cell = wb.getSheet(sheetName).getRow(rowNum).getCell(cellNum);

		// DataFormatter will convert the data into String format even if the data is in
		// numeric/boolean format
		DataFormatter dtf = new DataFormatter();
		String value = dtf.formatCellValue(cell);

		wb.close();
		return value;
	}
}