package webdriver;

import org.openqa.selenium.chrome.ChromeDriver;

public class Google {

	public static void main(String[] args) {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.google.com");
		driver.manage().window().maximize();
		String expTitle="GOOGLE";
		String actualTitle=driver.getTitle();
		System.out.println(actualTitle);
		
		if(expTitle.equalsIgnoreCase(actualTitle))
		{
			System.out.println("pass");
			
		}
		else {
			System.out.println("fail");
		}

	}

}
