package junit;

import org.junit.Before;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Relativexpath {
ChromeDriver driver;
	
	@Before
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https:/www.facebook.com");
		driver.manage().window().maximize();
		
	}
	@org.junit.Test
	public void loginFB() {
		driver.findElement(By.xpath("//input[@id='email']")).sendKeys("leclerc2222");
		driver.findElement(By.xpath("//input[@id='pass']")).sendKeys("i am stupid");
		driver.findElement(By.xpath("//button[@name=\'login\']")).click();
	}


}
