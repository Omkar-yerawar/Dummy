package basic;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class Test6 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.amazon.in/");
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		WebElement ele = driver.findElement(By.id("searchDropdownBox"));
		Select s = new Select(ele);
		s.selectByIndex(5);
		Thread.sleep(3);
		
		s.selectByValue("search-alias=collectibles");
		Thread.sleep(3000);
		
		s.selectByVisibleText("Electronics");
		Thread.sleep(3000);
		
		List<WebElement> options = s.getOptions();
		System.out.println(options.size());
		for(WebElement opt:options) {
			System.out.println(opt.getText());
		
		}
		driver.close();

	}

}
