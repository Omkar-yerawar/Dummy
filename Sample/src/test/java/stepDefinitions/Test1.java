package stepDefinitions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Test1 {
public WebDriver driver = new ChromeDriver();

@Given("user wants to enter URL")
public void user_wants_to_enter_url() {
    // Write code here that turns the phrase above into concrete actions
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://www.facebook.com/");
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	
    throw new io.cucumber.java.PendingException();
}

@When("user enters valid admin nad admin1")
public void user_enters_valid_admin_nad_admin1(String admin, String admin1) {
    // Write code here that turns the phrase above into concrete actions
	driver.findElement(By.id("email")).sendKeys(admin);
	driver.findElement(By.id("pass")).sendKeys(admin1);
    throw new io.cucumber.java.PendingException();
}

@Then("click on login button")
public void click_on_login_button() {
    // Write code here that turns the phrase above into concrete actions
	driver.findElement(By.name("login")).click();
    throw new io.cucumber.java.PendingException();
}

@Then("user should successfully login to application")
public void user_should_successfully_login_to_application() {
    // Write code here that turns the phrase above into concrete actions
    throw new io.cucumber.java.PendingException();
}

@Given("user wants to enter the URL")
public void user_wants_to_enter_the_url() {
    // Write code here that turns the phrase above into concrete actions
    throw new io.cucumber.java.PendingException();
}

@When("user enters invalid admin1 and admin123")
public void user_enters_invalid_admin1_and_admin123() {
    // Write code here that turns the phrase above into concrete actions
    throw new io.cucumber.java.PendingException();
}

}
