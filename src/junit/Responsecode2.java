package junit;

import java.util.List;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Responsecode2 {
	ChromeDriver driver;
	
	@Before
	public void SetUp() {
		driver=new ChromeDriver();
		driver.get("https://www.facebook.com/login/");
	}
	
	@Test
	public void responseCode() {
		List<WebElement>links=driver.findElements(By.tagName("a"));
		for(WebElement tmplink:links) {
			String link=tmplink.getAttribute("href");
		}
		
	}

}
