package Testng;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class Test1 {
	@Test(priority = 1,invocationCount = 3)
	public void mobile() {
		Reporter.log("mobile",true);
	}
	
	@Test(priority = 0)
	public void settings() {
		Reporter.log("settings",true);
	}
	
	
	@Test(priority = -1,invocationCount = 2)
	public void texts() {
		Reporter.log("texts",true);
	}

}
