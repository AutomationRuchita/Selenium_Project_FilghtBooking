package utils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import pages.HomePageNew;

public class base {
	protected WebDriver driver;
	
	
	@BeforeTest (alwaysRun = true)
	public void setUp() {
		
	driver = new ChromeDriver();	
	driver.manage().window().maximize();
	driver.get("https://blazedemo.com/");
	}
	

	@AfterTest (alwaysRun = true)
	public void tearDown() {
		System.out.println("After");
		driver.quit();
	}

}
