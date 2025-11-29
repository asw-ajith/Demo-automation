package testng;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Fblog {
	ChromeDriver driver;
	@BeforeTest
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://en-gb.facebook.com/");
		driver.manage().window().maximize();
		
	}
	@Parameters({"usrname","password"})
	@Test
	public void Loginpg(String usrname,int password) {
		driver.findElement(By.name("email")).sendKeys(usrname);
		driver.findElement(By.name("password")).sendKeys();
		driver.findElement(By.name("Login")).click();
		
		
	}

}
