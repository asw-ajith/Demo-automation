package junit;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TaskKP {
	ChromeDriver driver;
	
	@Before
	public void setup() {
	driver=new  ChromeDriver();
	driver.get("https://keralaproperty.in/");
	driver.manage().window().maximize();		
	}
	
	@Test
	public void KP() throws Exception {
		driver.findElement(By.xpath("/html/body/header/div[1]/div/a[1]")).click();
		driver.findElement(By.xpath("/html/body/div[3]/div/div/div/form/div[1]/input")).sendKeys("aswajithc56@gmail.com");
		driver.findElement(By.xpath("/html/body/div[3]/div/div/div/form/div[2]/input")).sendKeys("Trent@66");
		driver.findElement(By.xpath("/html/body/div[3]/div/div/div/form/input[2]")).click();
		Thread.sleep(2000);
		String a=driver.getCurrentUrl();
		String b="https://keralaproperty.in/member/myhome/";
		if(a.equalsIgnoreCase(b)) {
			System.out.println("Loggedin");
		}
		else {
			System.out.println("Not Loggedin");
		}
		

		
	}

}
