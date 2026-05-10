package tests;
import org.testng.annotations.Test;

import pages.ConfirmationPageNew;
import pages.HomePageNew;
import pages.PurchasePageNew;
import pages.ReservePageNew;
import org.testng.annotations.DataProvider;

import utils.base;

public class FlightBookingTest extends base{
	
	HomePageNew hp;
	ReservePageNew rs;
	
	//	Test- Verify homepage loads and dropdowns visible
  @Test (priority=1,groups="smoke")
  public void TC_01() { 
	  hp =new HomePageNew(driver);
	  hp.verifyHomePage();
  }
  
  //Test- Search flights with valid cities
  @Test(priority=2,groups="functional")
  public void TC_02() {
	  hp = new HomePageNew(driver);
	  hp.searchFight("Boston", "New York");
  }
  
  //Test- Complete a flight booking
  @Test(priority = 3,groups="functional")
  public void TC_03() {

    //  HomePageNew hp = new HomePageNew(driver);
      //hp.searchFight("Boston", "New York"); // MUST STEP

      ReservePageNew rs = new ReservePageNew(driver);
      rs.selectFlight("Virgin America"); // THEN click
  }
  
  //Test- Multiple bookings with different data sets
  @Test(dataProvider = "bookingData", priority = 4, groups="Data-driven")
  public void TC_04_MultipleBookings(
          String name,
          String address,
          String city,
          String state,
          String zip,
          String cardNumber,
          String month,
          String year,
          String nameOnCard) {

      // RESET PAGE FOR EACH ITERATION
      driver.get("https://blazedemo.com/");

      HomePageNew hp = new HomePageNew(driver);
      hp.searchFight("Boston", "New York");

      ReservePageNew rs = new ReservePageNew(driver);
      rs.selectFlight("United Airlines"); // or dynamic locator

      PurchasePageNew pp = new PurchasePageNew(driver);
      pp.bookFlight(name, address, city, state, zip, cardNumber, month, year, nameOnCard);
  }
  
  @DataProvider(name = "bookingData")
	public Object[][] getData() {
	    return new Object[][]{
	        {"Ruchita", "Pune", "Pune", "MH", "411001", "123456789012", "12", "2028", "Ruchita"},
	        {"Ruchi", "Mumbai", "Mumbai", "MH", "400001", "987654321098", "10", "2027", "Ruchi"}
	    };
	}
  
  //Test- Blank credit card
  @Test(dataProvider = "bookingDataWithBlankCard", priority = 5, groups="Negative")
  public void TC_05(
          String name,
          String address,
          String city,
          String state,
          String zip,
          String cardNumber,
          String month,
          String year,
          String nameOnCard) {

      // RESET PAGE FOR EACH ITERATION
      driver.get("https://blazedemo.com/");

      HomePageNew hp = new HomePageNew(driver);
      hp.searchFight("Boston", "New York");

      ReservePageNew rs = new ReservePageNew(driver);
      rs.selectFlight("United Airlines"); // or dynamic locator

      PurchasePageNew pp = new PurchasePageNew(driver);
      pp.bookFlight(name, address, city, state, zip, cardNumber, month, year, nameOnCard);
  }
  
  @DataProvider(name = "bookingDataWithBlankCard")
	public Object[][] getNoCardData() {
	    return new Object[][]{
	        {"abc", "Bangkok", "Pune", "MH", "411001", "", "12", "2028", "abc"}};
	}
  
  //TC06 - Invalid credit card characters
  @Test(dataProvider = "InvalidCard", priority = 6, groups="Negative")
  public void TC_06(
          String name,
          String address,
          String city,
          String state,
          String zip,
          String cardNumber,
          String month,
          String year,
          String nameOnCard) {

      // RESET PAGE FOR EACH ITERATION
      driver.get("https://blazedemo.com/");

      HomePageNew hp = new HomePageNew(driver);
      hp.searchFight("Boston", "New York");

      ReservePageNew rs = new ReservePageNew(driver);
      rs.selectFlight("United Airlines"); // or dynamic locator

      PurchasePageNew pp = new PurchasePageNew(driver);
      pp.bookFlight(name, address, city, state, zip, cardNumber, month, year, nameOnCard);
  }
  
  @DataProvider(name = "InvalidCard")
	public Object[][] invalidCardData() {
	    return new Object[][]{
	        {"abc", "Bangkok", "Pune", "MH", "411001", "", "12", "2028", "43#5*%4"}};
	}
  
  //TC07- Same departure and destination city
  @Test(priority = 7, groups="Negative")
  public void TC_07() {
	  hp = new HomePageNew(driver);
	  hp.searchFight("Boston", "Boston");
  }
 
	
}
