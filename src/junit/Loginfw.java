package junit;

import org.junit.After;
import org.junit.Before;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Loginfw {
	ChromeDriver driver;
	
	@Before
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https:/www.facebook.com");
		driver.manage().window().maximize();
		
	}
	@org.junit.Test
	public void loginFB() {
		driver.findElement(By.id("email")).sendKeys("leclerc2222");
		driver.findElement(By.id("pass")).sendKeys("i am stupid");
		driver.findElement(By.name("login")).click();
	}

}
