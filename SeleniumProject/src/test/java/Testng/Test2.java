package Testng;

import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Test2 {
	
	@BeforeSuite
	public void beforeSuite() {
		Reporter.log("BeforeSuite", true);
	}
	
	
	@BeforeClass
	public void beforeMethod() {
		Reporter.log("Beforemethod", true);
	}
	
	@BeforeTest
	public void beforeTest() {
		Reporter.log("BeforeTest", true);
	}
	
	@Test
	public void testmethod() {
		Reporter.log("test", true);
	}
	
	@AfterTest
	public void afterTest() {
		Reporter.log("aftertest", true);
	}
	
	@AfterMethod
	public void afterMethod() {
		Reporter.log("aftermethod", true);
	}
	
	@AfterSuite
	public void aftersuite() {
		Reporter.log("aftersuite", true);
	}
	
	@AfterClass
	public void afterClass() {
		Reporter.log("afterClass", true);
	}

}
