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

public class Fileupload {
	ChromeDriver driver;
	
	@BeforeTest
	public void SetUp() {
		driver=new ChromeDriver();
		driver.get("https://www.ilovepdf.com/pdf_to_word");
		driver.manage().window().maximize();
	}
	@Test
	public void fileUpload() throws Exception {
		driver.findElement(By.xpath("//*[@id=\"pickfiles\"]")).click();
		fileUpld("\"C:\\Users\\aswaj\\Downloads\\invoice.pdf\"");
		driver.findElement(By.xpath("//*[@id=\"processTaskTextBtn\"]")).click();
	
	}
	private void fileUpld(String Filepath) throws AWTException {
		StringSelection sel=new StringSelection(Filepath);
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(sel, null);
		
		Robot robo=new Robot();
		robo.keyPress(KeyEvent.VK_CONTROL);
		robo.keyPress(KeyEvent.VK_V);
		robo.keyRelease(KeyEvent.VK_V);
		robo.keyRelease(KeyEvent.VK_CONTROL);
		
		robo.delay(2000);
		robo.keyPress(KeyEvent.VK_ENTER);
		robo.keyRelease(KeyEvent.VK_ENTER);
		robo.delay(2000);
		
		
	}
	

}
