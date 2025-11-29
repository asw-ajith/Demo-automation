package testng;

import java.net.HttpURLConnection;
import java.net.URI;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Santamoni {
	ChromeDriver driver;
	
	@BeforeTest
	public void startUp() {
		driver=new ChromeDriver();
		
	}
	
	@BeforeTest
	public void urlLoading() {
		driver.get("https://santamonicaedu.in");
	}
	
	@Test
	public void brokeLink() throws Exception {
		List<WebElement>li=driver.findElements(By.tagName("a"));
		for(WebElement tmp:li) {
			String link=tmp.getAttribute("href");
			
			URI ob=new URI(link);
			HttpURLConnection con= (HttpURLConnection)ob.toURL().openConnection();
			int responseCode=con.getResponseCode();
			System.out.println(responseCode);
			
			if(responseCode==404) {
				System.out.println(link+"Broken linkk");
			}
			else {
				System.out.println(link+"ok");
			}
		}
	}

}


