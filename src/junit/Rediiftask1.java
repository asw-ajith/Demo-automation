package junit;

import java.util.List;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Rediiftask1 {
ChromeDriver driver;
	
	@Before
	public void setup() {
		driver = new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
	}
	
	@Test
	public void Task() {
		List<WebElement> li=driver.findElements(By.tagName("a"));
		int linkcount=li.size();
		if(linkcount==30) {
			System.out.println("30 links are present");	
		}
		
	else if(linkcount>30) {
		System.out.println("Greater than 30");
	}
	else {
		System.out.println("less than 30");
	}
		String pageSrc= driver.getPageSource();
		if(pageSrc.contains("Create a Rediffmail account")) {
			System.out.println("Text is present");
		}
		else {
			System.out.println("text is missing");
		}
		
	}

}
