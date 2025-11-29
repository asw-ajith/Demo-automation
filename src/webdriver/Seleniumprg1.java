package webdriver;

import org.openqa.selenium.chrome.ChromeDriver;

public class Seleniumprg1 {

	public static void main(String[] args) {
		ChromeDriver driver=new  ChromeDriver();
		driver.get("https://www.google.com/");
		driver.manage().window().maximize();
		//driver.close();
		//driver.quit();

	}

}
