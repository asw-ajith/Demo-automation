package junit;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Kpprg1 {
	ChromeDriver driver;
	@Before
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://keralaproperty.in/");
		driver.manage().window().maximize();
	}
	@Test
	public void kProper() {
		String title=driver.getTitle();
		System.out.println("Title="+title);
		
		WebElement dis=driver.findElement(By.xpath("//select[contains(@id,'saledistrict')]"));
		Select disSel=new Select(dis);
		disSel.selectByValue("8");
		
		WebElement log=driver.findElement(By.xpath("//img[contains(@src,'https://keralaproperty.in/img/logo.jpg')]"));
		if(log.isDisplayed()) {
			System.out.println("Logo is present");
		}
		else {
			System.out.println("Logo not present");
		}
	}


}
