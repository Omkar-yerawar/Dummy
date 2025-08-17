package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class VaccinationPage {

	@FindBy(id="nameVaccination")
	private WebElement nameInputBox;
	
	@FindBy(id="emailVaccination")
	private WebElement emailInputBox;
	
	@FindBy(id="ageVaccination")
	private WebElement ageInputBox;
	
	@FindBy(name="tel_no_1")
	private WebElement mobilePart1InputBox;
	
	
	@FindBy(name="tel_no_2")
	private WebElement mobilePart2InputBox;
	
	@FindBy(name="tel_no_3")
	private WebElement mobilePart3InputBox;
	
	
	@FindBy(id="address")
	private WebElement addressInputBox;
	
	@FindBy(id="Gender_0")
	private WebElement MaleRadioButton;
	
	
	@FindBy(id="Gender_1")
	private WebElement FemaleRadioButton;
	
	@FindBy(id="Gender_2")
	private WebElement OthersRadioButton;
	
	@FindBy(id="aadhaarVaccination")
	private WebElement aadharInputBox;
	
	
	@FindBy(id="sugar")
	private WebElement sugarLevelCheckBox;
	
	@FindBy(id="BP")
	private WebElement BPLevelCheckBox;
	
	@FindBy(xpath="//input[@type='submit' and @value = 'Submit']")
	private WebElement submitBtn;
	
	
	@FindBy(id="nameVaccinationError")
	private WebElement nameErrorMsg;
	
	@FindBy(id="emailVaccinationError")
	private WebElement emailErrorMsg;
	
	@FindBy(id="ageVaccinationError")
	private WebElement ageErrorMsg;
	
	@FindBy(id="aadhaarVaccinationError")
	private WebElement aadhaarErrorMsg;
	
	@FindBy(id="GenderVaccinationError")
	private WebElement genderErrorMsg;
	
	@FindBy(id="vaccinationView")
	private WebElement result;
	
	
	public VaccinationPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	public void setName(String name) {
		nameInputBox.sendKeys(name);
	}
	
	public void setEmail(String email) {
		emailInputBox.sendKeys(email);
	}
	
	
	public void setAge(String age) {
		ageInputBox.sendKeys(age);
	}
	
	public void setAadhar(String aadhar) {
		aadharInputBox.sendKeys(aadhar);
	
	}
	// mobile number setting logic
	public void setMobileNumber(String mobile) {
		
		if(mobile.length() == 0)return;
		
		if(mobile.length() < 8) {
			String mobilePart1 = mobile.substring(0,4);
			String mobilePart2 = mobile.substring(4);
			
			mobilePart1InputBox.sendKeys(mobilePart1);
			mobilePart2InputBox.sendKeys(mobilePart2);
			
			
		}
		else if(mobile.length() == 8) {
			String mobilePart1 = mobile.substring(0,4);
			String mobilePart2 = mobile.substring(4, 8);
			
			mobilePart1InputBox.sendKeys(mobilePart1);
			mobilePart2InputBox.sendKeys(mobilePart2);
		}
		else {
			String mobilePart1 = mobile.substring(0,4);
			String mobilePart2 = mobile.substring(4, 8);
			String mobilePart3 = mobile.substring(8);
			
			mobilePart1InputBox.sendKeys(mobilePart1);
			mobilePart2InputBox.sendKeys(mobilePart2);
			mobilePart3InputBox.sendKeys(mobilePart3);
		}
			
		
		
		
	}
	
	public void setAddress(String address) {
		addressInputBox.sendKeys(address);
	}
	
	public void setGenderToMale() {
		MaleRadioButton.click();
	}
	
	public void setGenderToFemale() {
		FemaleRadioButton.click();
	}
	
	public void setGenderToOthers() {
		OthersRadioButton.click();
	}
	
	public void setSugarLevel() {
		sugarLevelCheckBox.click();
	}
	
	public void setBPLevel() {
		BPLevelCheckBox.click();
	}
	
	public void clickSubmit() {
		submitBtn.click();
	}
	
	public String getResult() {
		return result.getText();
	}
	
	
	public String getNameErrorMsg() {
		return nameErrorMsg.getText();
	}
	
	public String getEmailErrorMsg() {
	    return emailErrorMsg.getText();
	}

	public String getAgeErrorMsg() {
	    return ageErrorMsg.getText();
	}

	public String getAadharErrorMsg() {
	    return aadhaarErrorMsg.getText();
	}

	public String getGenderErrorMsg() {
		return genderErrorMsg.getText();
	}


}
