package junit;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Alert {
	ChromeDriver driver;
	
	@Before
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("file:///C:/Users/aswaj/OneDrive/SWT/Alert.html ");
		driver.manage().window().maximize();
	}
	@Test
	public void alertDisplay() throws Exception {
		driver.findElement(By.xpath("html/body/input[1]")).click();
		
		org.openqa.selenium.Alert a=driver.switchTo().alert();
		Thread.sleep(2000);// wait for seconds
		a.accept();//accept or dismiss

		driver.findElement(By.xpath("html/body/input[2]")).sendKeys("Amith");
		driver.findElement(By.xpath("html/body/input[3]")).sendKeys("K Saji");
				
	}


}
