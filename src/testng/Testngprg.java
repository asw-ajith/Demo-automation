package testng;


import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Testngprg {
	@BeforeTest
	public void Setup() {
		System.out.println("Browser opening");
	}
	@BeforeMethod
	public void urlloading() {
		System.out.println("Open url");
	}
	@Test (priority=3, groups="sanity")
	public void test1() {
		System.out.println("Test 1");
	}
	@Test (priority=2,enabled=true)
	public void test2() {
		System.out.println("Test 2");
	}
	@Test(priority=1, groups= {"smoke","sanity"})
	public void test3() {
		System.out.println("Test 3");
	}
	@Test (priority=4,groups="regression")
	public void test4() {
		System.out.println("Test 4");
	}
	@AfterMethod
	public void result() {
		System.out.println("result");
	}
	@AfterTest
	public void tearDown() {
		System.out.println("closing");
		
	}

}
