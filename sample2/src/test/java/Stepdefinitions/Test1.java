package Stepdefinitions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Test1 {
	
	WebDriver driver;
	@Given("I launch the browser and open the Instagram login page")
	public void i_launch_the_browser_and_open_the_instagram_login_page() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.instagram.com/");
	    // Write code here that turns the phrase above into concrete actions
	    
	}

	@When("I enter the username {string}")
	public void i_enter_the_username(String username) {
	    // Write code here that turns the phrase above into concrete actions
		WebElement usernameField = driver.findElement(By.name("username"));
        usernameField.sendKeys(username);

	}

	@When("I enter the password {string}")
	public void i_enter_the_password(String password) {
	    // Write code here that turns the phrase above into concrete actions
		 WebElement passwordField = driver.findElement(By.name("password"));
	        passwordField.sendKeys(password);

	}

	@When("I click the login button")
	public void i_click_the_login_button() throws InterruptedException {
	    // Write code here that turns the phrase above into concrete actions
		WebElement loginButton = driver.findElement(By.xpath("//button[@type='submit']"));
        loginButton.click();
        Thread.sleep(10000);

	}

	@Then("I should br redirected to the Instagram home page")
	public void i_should_br_redirected_to_the_instagram_home_page() {
	    // Write code here that turns the phrase above into concrete actions
		String currentUrl = driver.getCurrentUrl();
        if (currentUrl.contains("instagram.com")) {
            System.out.println("Login successful. Redirected to: " + currentUrl);
        } else {
            System.out.println("Login failed or not redirected.");
        }

        driver.quit();

	}
}
