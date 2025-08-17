package Demo1;
package stepdefinitions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import io.cucumber.java.en.*;


public enum Instagram {
	public WebDriver driver;

    @Given("I launch the browser and open the Instagram login page")
    public void i_launch_the_browser_and_open_the_instagram_login_page() {
        
    }

    @When("I enter the username {string}")
    public void i_enter_the_username(String username) {
        WebElement usernameField = driver.findElement(By.name("username"));
        usernameField.sendKeys(username);
    }

    @When("I enter the password {string}")
    public void i_enter_the_password(String password) {
        WebElement passwordField = driver.findElement(By.name("password"));
        passwordField.sendKeys(password);
    }

    @When("I click the login button")
    public void i_click_the_login_button() throws InterruptedException {
        WebElement loginButton = driver.findElement(By.xpath("//button[@type='submit']"));
        loginButton.click();
        Thread.sleep(10000);
    }

    @Then("I should be redirected to the Instagram home page")
    public void i_should_be_redirected_to_the_instagram_home_page() {
        

    	String currentUrl = driver.getCurrentUrl();
        if (currentUrl.contains("instagram.com")) {
            System.out.println("Login successful. Redirected to: " + currentUrl);
        } else {
            System.out.println("Login failed or not redirected.");
        }

        driver.quit();

}

}
