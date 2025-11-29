package junit;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.chrome.ChromeDriver;

public class Junitprg1 {
	ChromeDriver driver;
	
	@Before
	public  void setUp() {
		driver=new ChromeDriver();
		driver.get("https://www.google.com");
		driver.manage().window().maximize();
		
	}
	@Test
	public void titleverification() {
		String expTitle="Google";
		String actTitle=driver.getTitle();
		
		if(expTitle.equalsIgnoreCase(actTitle))
		{
		System.out.println("passed");
		
		}
	
	else
	{
		System.out.println("failed");
	}
}


@After
public void tearDown() {
	driver.close();
		
	}
	

}



