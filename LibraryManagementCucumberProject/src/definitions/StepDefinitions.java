//DO NOT CHANGE THE GIVEN TEMPLATE CODE. 
package definitions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.firefox.FirefoxProfile;
import org.openqa.selenium.firefox.FirefoxBinary;
import org.openqa.selenium.support.ui.Select;
import java.util.concurrent.TimeUnit;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import setup.DriverSetup;
import io.cucumber.java.After;
import org.junit.*;

public class StepDefinitions {

    WebDriver driver;
	static String verifyTitle = null;
	static String verifyName = null;
	public static String getVerifyTitle() {
		return verifyTitle;
	}

	public static void setVerifyTitle(String verifyTitle) {
		StepDefinitions.verifyTitle = verifyTitle;
	}
	public static String getVerifyName() {
		return verifyName;
	}
	public static void setVerifyName(String verifyName) {
		StepDefinitions.verifyName = verifyName;
	}

    //DO NOT CHANGE GIVEN SET OF CODE TO CREATE 'DRIVER'
	@Given("^Start the firefox browser and open the application$")
	public WebDriver setUp() {
	    driver = DriverSetup.getDriver();
	    driver.get("https://webapps.tekstac.com/LibraryManagementCucumber/");
	    driver.manage().window().maximize();
	    // Create driver instance by calling getDriver method and assign to the variable 'driver' and return it.
        // Navigate to the weburl.
        return driver;
			
	}
	
	@When("^check the title \"([^\"]*)\"$")
	public void checkTitle(String Title){
	    String actualTitle = driver.findElement(By.tagName("h1")).getText().trim();
	    verifyTitle = actualTitle;
	    Assert.assertEquals(Title,actualTitle);
	   //  setVerifyTitle(n);
	    
	}

    @When("^enter borrower details \"([^\"]*)\" \"([^\"]*)\" \"([^\"]*)\" \"([^\"]*)\" \"([^\"]*)\" \"([^\"]*)\"$")
    public void enterBorrowerDetail(String Name,String Type,String Date,String BookName,String BookAuthor,String BookCategory)
    {
         driver.findElement(By.id("borrowername")).clear();
        driver.findElement(By.id("borrowername")).sendKeys(Name);
        
       if(Type.equalsIgnoreCase("Member")){
           driver.findElement(By.id("type1")).click();
       }
        else{
            driver.findElement(By.id("type2")).click();
        }
        driver.findElement(By.id("borrowerdate")).clear();
        driver.findElement(By.id("borrowerdate")).sendKeys(Date);
        
        driver.findElement(By.id("bookname")).clear();
        driver.findElement(By.id("bookname")).sendKeys(BookName);
        
         driver.findElement(By.id("bookauthor")).clear();
        driver.findElement(By.id("bookauthor")).sendKeys(BookAuthor);
        
        
        new Select(driver.findElement(By.id("bookcategory"))).selectByVisibleText(BookCategory);
        
        
        
    }
    
    @Then("register {string}")
    public void register(String name) throws InterruptedException{
        
        driver.findElement(By.xpath("//input[@value='Add']")).click();
        
        // driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS);
        Thread.sleep(500);
        
        verifyName = driver.findElement(By.xpath("//div[@id='result']//table//tr[2]/td[1]")).getText().trim();
       
       Assert.assertEquals(name,verifyName);
        
        
    }
    
    
    // CREATE THE REQUIRED STEP DEFINITIONS NEEDED FOR THE SCENARIO in 'LibraryManagement.feature'
	// Note: Given to start firefox is already given as code template

}