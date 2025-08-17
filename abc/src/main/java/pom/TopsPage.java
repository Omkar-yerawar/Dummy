package pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class TopsPage {
	@FindBy(xpath="//a[@data-tippy-content=\"Add to Wishlist\"]")
	private WebElement addtowishlist;
	
	public TopsPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	public void wishlist() {
		addtowishlist.click();
	}

}
