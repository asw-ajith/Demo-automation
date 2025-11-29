package junit;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Logoverify {
	ChromeDriver driver;
	
	@Before
	public void start() {
		driver=new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		driver.manage().window().maximize();
		
	}
	
	@Test
	public void logo() {
		
		WebElement log=driver.findElement(By.xpath("/html/body/div[1]/div/div/[1]/a/img"));
		Boolean b=log.isDisplayed();
		if(b==true)
		{
			System.out.println("Logo Present");
		}
		else
		{
			System.out.println("Logo Not Found");
		}

	}

}
