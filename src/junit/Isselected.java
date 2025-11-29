package junit;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Isselected {
	ChromeDriver driver;
	
	@Before
	public void setup() {
		driver=new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		driver.manage().window().maximize();
	}
	
	@Test
	public void isSelected(){
		WebElement sel=driver.findElement(By.xpath("//*[contains@value,'m')]"));
		WebElement sel1=driver.findElement(By.xpath("//*[contains@value,'f')]"));
		if(sel.isSelected()) {
			System.out.println("male selected");
		}
		else if(sel1.isSelected()) {
			System.out.println("female selected");
			
		}
		
	}

}
