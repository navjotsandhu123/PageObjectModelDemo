package test;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.CheckoutPage;
import pages.FavoritesPage;
import pages.HomePage;
import pages.OrdersPage;
import pages.SignInPage;

public class EndTests extends BaseTest {
	String username;
	@Test(priority=1)
	  
	  public void SigninpageTest() throws InterruptedException {
		  
		  SignInPage signin= new SignInPage(driver);
		 
		  signin.clickusername();
		 username = signin.getusernametext();
		System.out.println(username);
		  signin.clickusernametext();
		 
		  signin.clickpassword();
		  signin.clickpasswordtext();
		  signin.clickloginbutton();
		  
		  
		  Thread.sleep(3000);
	  }
	
	
  @Test(priority=2)
  public void HomePageTest() throws InterruptedException {
	  
	  String actualpagetitle=driver.getTitle();
	  String expectedpagetitle="StackDemo";
	  Assert.assertEquals(actualpagetitle, expectedpagetitle);
	  
	  HomePage home = new HomePage(driver);
	  
	  
	 String actualwelcomeusername =home.getusertagname();
	  
	  Assert.assertEquals(actualwelcomeusername, username);
	  
	 boolean ismenulistdisplayed =home.topmenulinks();
	 Assert.assertTrue(ismenulistdisplayed);
	  
	 boolean isvendorslistdisplayed=home.Vendornamelist();
	 Assert.assertTrue(isvendorslistdisplayed);
	 
	 home.clicksamsunglink();
	 boolean aresamsungphonesdisplayed =home.listofsamsungphones();
	 Assert.assertTrue(aresamsungphonesdisplayed);
	 
	 Thread.sleep(3000);
	  
	 home.clickapplelink();
	  
	  home.searchtabdisplay();
	  home.clickaddtocartiphone12();
	  home.clickcheckout();
	  
  }
  
  @Test(priority=3)
  public void CheckoutPageTest() throws InterruptedException {
	  
	  HomePage home = new HomePage(driver);

	  CheckoutPage checkout = new CheckoutPage(driver);
	  checkout.enterfirstname();
	  checkout.enterlastname();
	  checkout.enteraddress();
	  checkout.enterprovince();
	  checkout.enterpostalcode();
	  checkout.clicksubmitbutton();
	  
	  String expectedconfirmation =checkout.getconfirmationmessagetext();
	  String actualconfirmation ="Your Order has been successfully placed.";
	  Assert.assertEquals(expectedconfirmation, actualconfirmation);
	  
	  
	  checkout.clickcontinueshoppingbutton();
	  
	  home.clickorderslink();
	  
	  Thread.sleep(3000);
	  
	  
	  
  }
  
  @Test(priority=4)
  
  public void OrdersPageTest() {
	  HomePage home = new HomePage(driver);

	  OrdersPage orders = new OrdersPage(driver);
	  
	  int sizeofordersrow=orders.placeorderrow();
	  Assert.assertEquals(sizeofordersrow,2);
	  orders.clickhomebutton();
	  
  }
  
  
  @Test(priority=5)
  
  public void FavoritesPageTest() throws InterruptedException {
	  
	  HomePage home = new HomePage(driver);

	 

	  FavoritesPage favorites = new FavoritesPage(driver);
	  
	  Thread.sleep(3000);
	  home.clickfavoritesbutton();
	  	  
	  home.clickfavoriteslink();
	  
	  Thread.sleep(3000);
	  int sizeoffavoritesrow=favorites.favoritesrowsize();
	  Assert.assertEquals(sizeoffavoritesrow,1);
	  
  }
  
  
}
