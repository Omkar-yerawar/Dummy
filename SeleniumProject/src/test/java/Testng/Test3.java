package Testng;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class Test3 {

	@DataProvider
	public Object[][] getData() {
		Object[][] a = new Object[3][2];
		a[0][0] = "Dishan";
		a[0][1] = "qwerty";
		
		a[1][0] = "12345";
		a[1][1] = "56789";
		
		a[2][0] = "!@#$%^";
		a[2][1] = "!@#$%";
		return a;
	}
	
	@Test(dataProvider = "getData")
	public void userDetails(String username, String password) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.findElement(By.id("email")).sendKeys(username);
		driver.findElement(By.id("pass")).sendKeys(password);
	}
}
