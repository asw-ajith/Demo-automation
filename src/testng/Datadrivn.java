package testng;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Datadrivn {
ChromeDriver driver;
	
	@BeforeTest
	public void setUp() {
		driver=new ChromeDriver();
		driver.manage().window().maximize();
	}
	
	@Test
	public void dataDriven() throws IOException {
		driver.get("https://www.facebook.com/");
		FileInputStream fil=new FileInputStream("C:\\Users\\SHIBIN\\OneDrive\\lumm.xlsx");
		XSSFWorkbook wb=new XSSFWorkbook(fil);
		XSSFSheet sh=wb.getSheet("Sheet1");
		int rowCount=sh.getLastRowNum();
		
		for(int i=0;i<=rowCount;i++) {
			String userName=sh.getRow(i).getCell(0).getStringCellValue();
			System.out.println("UserName ="+userName);
			String passWord=sh.getRow(i).getCell(1).getStringCellValue();
			System.out.println("PassWord ="+passWord);
			
			driver.findElement(By.name("email")).clear();
			driver.findElement(By.name("email")).sendKeys(userName);
			driver.findElement(By.name("pass")).clear();
			driver.findElement(By.name("pass")).sendKeys(passWord);
			driver.findElement(By.name("login")).click();
		}
	}

}
