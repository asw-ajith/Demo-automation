package testng;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Actiionclassprg {
	ChromeDriver driver;
	
	@BeforeTest
	public void setup() {
		driver=new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		driver.manage().window().maximize();
		
	}
	
	@Test
	public void copypaste() {
		WebElement fullName=driver.findElement(By.xpath("//*[contains(@name,'name')]"));
		WebElement chooseid=driver.findElement(By.xpath("//*[contains(@name,'login')]"));
		fullName.sendKeys("charles leclerc");
		Actions ob=new Actions (driver);
		ob.keyDown(fullName,Keys.CONTROL).sendKeys("a").keyUp(Keys.CONTROL);
		ob.keyDown(fullName,Keys.CONTROL).sendKeys("c").keyUp(Keys.CONTROL);
		ob.keyDown(chooseid,Keys.CONTROL).sendKeys("v").keyUp(Keys.CONTROL);
		ob.perform();

		
		
	}

}
