package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class ConfirmationPageNew {
	
	WebDriver driver;
	String getMsg;
	
	public ConfirmationPageNew(WebDriver driver) {
		this.driver =driver;
		
	}
	//Locator
	By successMsg = By.tagName("h1");
	
	public void getConfirmationMessage(String msg) {
		String getMsg = driver.findElement(successMsg).getText();
		
		
	}
	
	public void verifyMsg() {
		Assert.assertTrue(driver.findElement(successMsg).isDisplayed(),"Message not displayed");

	}
}
