package testng;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Parameterized {
	@Parameters("f1")
	@Test
	public void parameter(String f1) {
		System.out.println("value="+f1);
	}

}
