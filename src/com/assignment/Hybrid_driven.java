
package com.assignment;
import static com.webdriver.DriverSetup.driver;


	import java.io.File;
	import java.io.IOException;

	import org.apache.poi.openxml4j.exceptions.InvalidFormatException;
	import org.apache.poi.ss.usermodel.Cell;
	import org.apache.poi.ss.usermodel.CellType;
	import org.apache.poi.ss.usermodel.Row;
	import org.apache.poi.ss.usermodel.Sheet;
	import org.apache.poi.xssf.usermodel.XSSFWorkbook;
	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.edge.EdgeDriver;
	import org.testng.annotations.DataProvider;
	import org.testng.annotations.Test;


	public class Hybrid_driven {
		@DataProvider(name  ="jagruti")
		public Object[][] input() throws InvalidFormatException, IOException {
			Object[][] data=null;
			
			//1.to assign a filepath
			String filepath= "D:\\Book2.xlsx";
			//2.to make a file
			File file =new File(filepath);
//			3.to open a excel File
			XSSFWorkbook workbook =new XSSFWorkbook(file);
//			4.to open a particular
			Sheet sheet =workbook.getSheet("Sheet1");
//			5.to get Number ofNumber Rows
			int nrow=sheet.getPhysicalNumberOfRows();
			System.out.println("no of rows :"+nrow);
			//array intialization
			data=new Object[nrow][];
			
			for (int i = 0; i < data.length; i++) {
				//6.to select each row
				Row row =sheet.getRow(i);
				 
				int ncol=row.getPhysicalNumberOfCells();
				System.out.println("no of col :"+ncol);
				data[i]= new String[ncol];
				
				for (int j = 0; j < data[i].length; j++) {
					//7.to select a particulaer col
					Cell cell= row.getCell(j);
					//8.to set all cell data into string
					cell.setCellType(CellType.STRING);
					//9.to get data frm the cell
					data[i][j]=cell.getStringCellValue();
				}
			}
			
	  return data;		
		}
		WebDriver driver;
		@Test(dataProvider = "jagruti")
		public void test(String keyword,String data) throws InterruptedException {
			
			if (keyword.equalsIgnoreCase("open browser")) {
				System.setProperty("webdriver.edge.driver", "D:\\Jagu\\msedgedriver.exe");
				driver=new EdgeDriver();
				driver.manage().window().maximize();
				
			}else if (keyword.equalsIgnoreCase("enter url")) {
				driver.get(data);
				
			}else if (keyword.equalsIgnoreCase("enter username")) {
				driver.findElement(By.id("user-name")).sendKeys(data);
				Thread.sleep(2000);
			
			}else if (keyword.equalsIgnoreCase("enter password")) {
				driver.findElement(By.id("password")).sendKeys(data);
				Thread.sleep(2000);
			}else if (keyword.equalsIgnoreCase("click login")) {
				driver.findElement(By.id("login-button")).click();
				Thread.sleep(3000);
			}else if (keyword.equalsIgnoreCase("close bowser")) {
			
				driver.close();

	}
	}
	}



