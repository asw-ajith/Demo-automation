package testng;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Indiancoffe {
ChromeDriver driver;
		
		@BeforeTest
		public void setUp() {
			driver=new ChromeDriver();
			driver.get("https://www.indiancoffeehouse.com/#");
			driver.manage().window().maximize();
		}
		
		@Test
		public void iCH() {
			WebElement logo= driver.findElement(By.xpath("/html/body/section[1]/div/div/div/div/a/img"));
			if(logo.isDisplayed()) {
				System.out.println("LOGO IS PRESENT");
			}
			else {
				System.out.println("LOGO IS NOT PRESENT");
			}
			
			driver.findElement(By.xpath("/html/body/section[1]/div/div/div/nav/ul/li[2]/a")).click();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
			
			driver.findElement(By.linkText("ABOUT US")).click();
			
			String expTitle="Indian coffee house";
			String actTitle=driver.getTitle();
			if(expTitle.equalsIgnoreCase(actTitle)) {
				System.out.println("TITLE VERIFIED");
			}
			else {
				System.out.println("TITLE NOT VERIFIED");
			}
			
			JavascriptExecutor js=(JavascriptExecutor)driver;
			js.executeScript("window.scrollBy(0, 850)");
			
			driver.findElement(By.xpath("/html/body/footer/div/div/div[2]/a[7]/li")).click();
			
			driver.findElement(By.xpath("/html/body/div[2]/div[2]/section/div/div/div[2]/div/input[1]")).sendKeys("QWERTY");
			driver.findElement(By.xpath("/html/body/div[2]/div[2]/section/div/div/div[2]/div/input[2]")).sendKeys("123456789");
			driver.findElement(By.xpath("/html/body/div[2]/div[2]/section/div/div/div[2]/div/input[3]")).sendKeys("123@gmail.com");
			driver.findElement(By.xpath("/html/body/div[2]/div[2]/section/div/div/div[2]/div/textarea")).sendKeys("HIIIIII");
			driver.findElement(By.xpath("/html/body/div[2]/div[2]/section/div/div/div[2]/div/button")).click();

		}

	}


