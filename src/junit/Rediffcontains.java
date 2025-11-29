package junit;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Rediffcontains {
ChromeDriver driver;
	
	@Before
	public void setup() {
		driver=new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		driver.manage().window().maximize();
		
	}
	@Test
	public void Xpathpg() {
		driver.findElement(By.xpath("//*[contains(@name,'name')]")).sendKeys("leclerc124");
		driver.findElement(By.xpath("//*[contains(@value,'Check availability')]")).click();
		
		
	}

}
