package junit;

import java.net.HttpURLConnection;
import java.net.URI;
import org.junit.After;
import org.junit.Test;
import org.openqa.selenium.chrome.ChromeDriver;

public class Responsecode {
	ChromeDriver driver;
	//@Before
	//public void startUp() {
		String link="https://www.facebook.com/login/";
	//}
	
	
	@Test
	public void responseCode() throws Exception {
		URI ob=new URI(link);
	HttpURLConnection con=(HttpURLConnection)ob.toURL().openConnection();
	int responseCode=con.getResponseCode();
	System.out.println(responseCode);
	if(responseCode==200) {
		System.out.println(link+"---Successful link");
	}
	else if(responseCode==400) {
		System.out.println(link+"====Unsuccessful");
	}
	else {
		System.out.println("Otherlink");
	}
		
	}


	
	}


