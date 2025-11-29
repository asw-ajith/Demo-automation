package testng;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Datadriven {
	ChromeDriver driver;
	
	@BeforeTest
	public void setup() {
		driver=new ChromeDriver();
		driver.manage().window().maximize();
	}
	@Test
	public void DataDriven() throws IOException {
		driver.get("https://en-gb.facebook.com/");
		FileInputStream fil=new FileInputStream("\"C:\\Users\\aswaj\\OneDrive\\SWT\\Shbincoder.xlsx\"");
		XSSFWorkbook wb=new XSSFWorkbook(fil);
		XSSFSheet sh=wb.getSheet("Sheet1");
		int rowCount=sh.getLastRowNum();
		
		for(int i=0;i<=rowCount;i++) {
			String userName=sh.getRow(i).getCell(0).getStringCellValue();
			System.out.println("UserName ="+userName);
			String passWord=sh.getRow(i).getCell(1).getStringCellValue();
			System.out.println("PassWord ="+passWord);
			
			driver.findElement(By.name("email")).sendKeys(userName);
			driver.findElement(By.name("pass")).sendKeys(passWord);
	}
		
	}
}

