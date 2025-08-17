package pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Instagram {
	@FindBy(name="username")
	private WebElement emailtextBox;
	
	@FindBy(name="password")
	private WebElement passwordtextBox;
	
	public Instagram(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	public void emailAddress(String email) {
		emailtextBox.sendKeys(email);
	}
	
	public void password(String pwd) {
		passwordtextBox.sendKeys(pwd);
	}

}
