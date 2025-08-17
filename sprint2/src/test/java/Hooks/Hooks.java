package Hooks;

import org.openqa.selenium.WebDriver;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import setup.DriverSetup;
import utilsjava.Configreader;

import java.time.Duration;

public class Hooks {
	
	 public static WebDriver driver;
	    Configreader reader = new Configreader();

	    @Before
	    public void setup() {
	        driver = DriverSetup.getWebDriver();
	        driver.get(reader.getProperty("TEST_URL1"));
	        driver.manage().window().maximize();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	    }

	    @After
	    public void tearDown() {
	        if (driver != null) {
	            driver.quit();
	        }
	    }

}
