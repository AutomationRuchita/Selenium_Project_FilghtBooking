package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class PurchasePageNew {

    WebDriver driver;

    public PurchasePageNew(WebDriver driver) {
        this.driver = driver;
    }

    // Locators
   final static By name = By.id("inputName");
   final static By address = By.id("address");
   final static By city = By.id("city");
   final static By state = By.id("state");
   final static By zipCode = By.id("zipCode");

   final static By cardType = By.id("cardType");
   final static By cardNumber = By.id("creditCardNumber");
   final static By month = By.id("creditCardMonth");
   final static By year = By.id("creditCardYear");
   final static By nameOnCard = By.id("nameOnCard");

   final static By purchaseBtn = By.cssSelector("input[type='submit']");

    // Actions
    public void bookFlight(String nm, String addr, String ct, String st,
                           String zip, String cardNum, String monthVal,
                           String yearVal, String cardName) {

        driver.findElement(name).sendKeys(nm);
        driver.findElement(address).sendKeys(addr);
        driver.findElement(city).sendKeys(ct);
        driver.findElement(state).sendKeys(st);
        driver.findElement(zipCode).sendKeys(zip);

        driver.findElement(cardNumber).sendKeys(cardNum);
        driver.findElement(month).clear();
        driver.findElement(month).sendKeys(monthVal);
        driver.findElement(year).clear();
        driver.findElement(year).sendKeys(yearVal);

        driver.findElement(nameOnCard).sendKeys(cardName);

        driver.findElement(purchaseBtn).click();
    }
}