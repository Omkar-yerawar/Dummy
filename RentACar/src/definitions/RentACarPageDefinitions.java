package definitions;

import java.util.*;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

import setup.DriverSetup;
import io.cucumber.java.DataTableType;
import io.cucumber.java.ParameterType;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import tests.CarRentalForm;
import tests.CarType;


public class RentACarPageDefinitions {

    public static WebDriver driver;
    public static String successMessage;
    public static String baseUrl="https://webapps.tekstac.com/RentaCar/";
   
    // Add the DataTableType Annotation
    @DataTableType
    public CarRentalForm mapToRentalForm(List<String> entry) {
        
        
        // Returns a new CarRentalForm object, mapping values from the provided entry list. 
        // Each field (name, contact number, address, travel date, duration, license number, and payment mode) is extracted from the list and passed to the CarRentalForm constructor.
        return new CarRentalForm(
            entry.get(0),
            entry.get(1),
            entry.get(2),
            entry.get(3),
            entry.get(4),
            entry.get(5),
            entry.get(6)
            );
    }

    // Add the ParameterType Annotation with parameter (".*")
    @ParameterType(".*")
    public CarType carType(String type) {
        // Returns a new CarType object, initializing it with the provided type value. 
        // The type represents the car type to be used in the form.
        return new CarType(type);
    }

    @Given("open the Rent A Car form page")
    public void open_Rent_A_Car_Page() {
            
        driver = DriverSetup.getDriver();
        driver.get(baseUrl);
            
    }
    
    @When("enter rental details")
    public void enter_rental_details(CarRentalForm form) throws Exception{
        driver.findElement(By.id("name")).sendKeys(form.name);
        driver.findElement(By.id("number")).sendKeys(form.contactNumber);
        driver.findElement(By.id("address")).sendKeys(form.address);
        // date 
        JavascriptExecutor js = (JavascriptExecutor)driver;
        js.executeScript("document.getElementById('traveldate').value = '"+ form.travelDate +"'");
        driver.findElement(By.id("duration")).sendKeys(form.duration);
        driver.findElement(By.id("license")).sendKeys(form.licenseNumber);
        
        if(form.paymentMode.equalsIgnoreCase("Net Banking")){
            driver.findElement(By.id("netbanking")).click();
        }
        else {
            driver.findElement(By.id("cod")).click();
        }
    }
    
    @When("Select car type {carType}")
    public void select_car_type(CarType type){
        new Select(driver.findElement(By.id("cartype"))).selectByVisibleText(type.carType);
    }
    @Then("Submit the form")
    public void submit_the_form(){
        
            driver.findElement(By.id("submit")).click();
        
    }
    
    @Then("Get the result")
    public void get_the_result(){
        successMessage = driver.findElement(By.id("result")).getText();
        System.out.println("We are getting the result");
    }
    
    // One step definition has been added for reference. Add the remaining steps as described.

    
}
