package testng;

import java.io.File;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Screenshot {
ChromeDriver driver;
	
	@BeforeTest
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("file:///C:/Users/aswaj/OneDrive/SWT/Alert.html");
	}
	
	@Test
	public void screenShot() throws Exception {
		File c=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(c, new File("C:\\Users\\aswaj\\Pictures\\ss\\screensht.png"));
		
		WebElement buttn=driver.findElement(By.xpath("/html/body/input[1]"));
		File buttonImg= buttn.getScreenshotAs(OutputType.FILE);
		FileHandler.copy(buttonImg, new File("./screenshot/buttkknss.png"));


	}
}
