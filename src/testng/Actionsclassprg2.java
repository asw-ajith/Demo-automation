package testng;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Actionsclassprg2 {
ChromeDriver driver;
	
	@BeforeTest
	public void setup() {
		driver=new ChromeDriver();
		driver.get("https://demo.guru99.com/test/simple_context_menu.html");
		driver.manage().window().maximize();
		
	}
	
	@Test
	public void mouse() throws InterruptedException {
	
		WebElement click=driver.findElement(By.xpath("/html/body/span"));
		WebElement ab=driver.findElement(By.xpath("/html/body/ul/li[1]/span"));
		WebElement click1=driver.findElement(By.xpath("/html/body/button"));
		Actions act=new Actions(driver);
		act.contextClick(click).perform();
		ab.click();
		driver.switchTo().alert().accept();
		act.doubleClick(click1).perform();
		Alert a=driver.switchTo().alert();
		Thread.sleep(3000);
		String alertText=a.getText();
		a.accept();
		System.out.println("Text: "+alertText);
		
		
		
	}

}
