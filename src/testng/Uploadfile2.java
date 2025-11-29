package testng;
import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Uploadfile2 {
	ChromeDriver driver;
	
	@BeforeTest
	public void setup() {
		driver=new ChromeDriver();
		driver.get("https://demo.guru99.com/test/upload/");
		driver.manage().window().maximize();	
	}
	
	@Test
	public void Fileup() throws Exception {
		driver.findElement(By.xpath("//*[@id=\"uploadfile_0\"]")).click();
		Thread.sleep(4000);
		fileUp("\"C:\\Users\\aswaj\\Downloads\\invoice.pdf\"");
		
	}

	private void fileUp(String Ari) throws Exception {
		StringSelection sel=new StringSelection(Ari);
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(sel, null);
		
		Robot robo=new Robot();
		robo.keyPress(KeyEvent.VK_CONTROL);
		robo.keyPress(KeyEvent.VK_V);
		
		
	}

}
