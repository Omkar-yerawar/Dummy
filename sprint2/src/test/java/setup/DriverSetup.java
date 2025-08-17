package setup;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class DriverSetup {

public static WebDriver driver ;
	
	// WebDriver setup using Singleton Design Pattern
	public static WebDriver getWebDriver() {
		if(driver == null) {
			driver = new ChromeDriver();
		}
		
		return driver;
	}
}
