package webdriver;

import org.openqa.selenium.chrome.ChromeDriver;

public class Finding {

	public static void main(String[] args) {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.google.com");
		driver.manage().window().maximize();
		String pagesrc=driver.getPageSource();
		
		if(pagesrc.contains("bottle"))
		{
			System.out.println("text present");
		}
		else {
			System.out.println("text umbii");
		}
			

	}

}
