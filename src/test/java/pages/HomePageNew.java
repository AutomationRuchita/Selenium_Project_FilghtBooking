package pages;

	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.support.ui.Select;
	import org.testng.Assert;

import utils.base;

	public class HomePageNew{
		
		
		WebDriver driver;
		
		public HomePageNew(WebDriver driver) {
	        this.driver = driver; // assign properly
	
		}

		final static By departureCity=By.name("fromPort");
		final static By destinationCity=By.name("toPort");
		final static By findflight=By.cssSelector("input[type='submit']");
		
		
		public void searchFight(String from, String to ) {
			new Select(driver.findElement(departureCity)).selectByVisibleText(from);
			new Select(driver.findElement(destinationCity)).selectByVisibleText(to);
			driver.findElement(findflight).click(); 
		}

		public void verifyHomePage() {
			Assert.assertTrue(driver.findElement(departureCity).isDisplayed(),"Homepage not displayed");

		}
	}

