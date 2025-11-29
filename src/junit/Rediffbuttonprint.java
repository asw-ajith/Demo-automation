package junit;

import java.util.List;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Rediffbuttonprint {
ChromeDriver driver;
	
	@Before
	public  void Rediff() {
		driver=new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		driver.manage().window().maximize();
	}
	@Test
	public void checkavail() {
		WebElement chkButton=driver.findElement(By.xpath("//*[conyains@value,'check availability')]"));
		String btn=chkButton.getAttribute("value");
		System.out.println("Text :"+btn);
		
	}

}
