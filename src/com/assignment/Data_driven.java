
package com.assignment;


import java.io.File;
import java.io.IOException;
//import java.sql.RowId;

import org.apache.poi.openxml4j.exceptions.InvalidFormatException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;

import org.apache.poi.ss.usermodel.Sheet;
//import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;


public class Data_driven{

public String[][] input() throws InvalidFormatException, IOException {
	String[][] data = null;

	// 1.to assign a filepath
	String filepath = "D:\\Book4.xlsx";
	// 2.to mAKE A FILE
	File file = new File(filepath);
	// 3.to open a excel file
	XSSFWorkbook workbook = new XSSFWorkbook(file);
	// 4.to open a particular sheet
	Sheet sheet = workbook.getSheet("Sheet1");

	// 5.to get number of rows\
	int nrow = sheet.getPhysicalNumberOfRows();
	System.out.println("no of rows :"+nrow);
	// array intialization
	data = new String[nrow][];

	for (int i = 0; i < data.length; i++) {
		// 6.to select each row
		Row row = sheet.getRow(i);

		int ncol = row.getPhysicalNumberOfCells();
		System.out.println("no of col :" + ncol);
		data[i] = new String[ncol];

		for (int j = 0; j < data[i].length; j++) {
			// 7.to select a particular col
			Cell cell = row.getCell(j);
			// 8.to set all cell data into string
			cell.setCellType(CellType.STRING);
			// 9.to get data frm the cell
			data[i][j] = cell.getStringCellValue();

		}

	}

	return data;

}
@Test
public void test() throws InvalidFormatException, IOException, InterruptedException {
	String[][] data =input();
	for (int i = 0; i < data.length; i++) {
	
		
	
	driver.get("https://www.saucedemo.com/");
	driver.findElement(By.id("user-name")).sendKeys(data[i][0]);
	Thread.sleep(2000);
	driver.findElement(By.id("password")).sendKeys(data[i][1]);
	Thread.sleep(2000);
	driver.findElement(By.id("login-button")).click();
	Thread.sleep(2000);
	
}

}
}
