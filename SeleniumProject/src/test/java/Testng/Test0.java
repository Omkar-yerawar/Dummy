package Testng;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class Test0 {

	
	@Test(priority = 1)
	public void calls() {
		Reporter.log("calls",true);
	}
	
	@Test(priority = 0)
	public void settings() {
		Reporter.log("settings",true);
	}
	
	
	@Test(priority = -1)
	public void chats() {
		Reporter.log("chats",true);
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
