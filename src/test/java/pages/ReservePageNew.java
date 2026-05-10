package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ReservePageNew {
    WebDriver driver;

    final String selectFlight = "//tr[td[contains(text(),'%s')]]//input[@type='submit']";

    public ReservePageNew(WebDriver driver) {
        this.driver = driver;
    }

    public void selectFlight(String filterName) {

        By flightBtn = By.xpath(String.format(selectFlight, filterName));

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(flightBtn));

        btn.click();
    }

	/*WebDriver driver;

	final String selectFlight = "";

	public ReservePageNew(WebDriver driver) {
		this.driver = driver;
	}

	
	public void selectFlight(String filterName) {
		System.out.println(String.format(selectFlight, filterName));
		driver.findElement(By.xpath(String.format(selectFlight, filterName))).click();
		
	}*/
}