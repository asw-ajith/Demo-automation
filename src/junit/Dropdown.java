package junit;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Dropdown {
	ChromeDriver driver;
	
	@Before
	public void ssetup() {
		driver = new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
	}
	
	@Test
	public void Logoverify() {
		
	
	WebElement day=driver.findElement(By.xpath("//*[contains(@name,'DOB_Day')]"));
	Select daySlt=new Select(day);
	daySlt.selectByValue("07");
	
	WebElement month=driver.findElement(By.xpath("//*[contains(@name,'DOB_Month')]"));
	Select monthSlt=new Select(month);
	monthSlt.selectByValue("10");
	
	WebElement year=driver.findElement(By.xpath("//*[contains(@name,'DOB_Year')]"));
	Select yearSlt=new Select(year);
	yearSlt.selectByValue("2004");
			
	
	
	
	}
 
}
