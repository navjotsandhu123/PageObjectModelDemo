package pages;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	
public HomePage(WebDriver driver) {
	
	PageFactory.initElements(driver,this);
}
@FindBy(xpath="//span[text()='demouser']")
WebElement usertagname;



@FindBy(xpath="//div//a[@class='Navbar_link__3Blki menu-item']")
List<WebElement>topbarmenulinks;

public boolean topmenulinks() {
	boolean ismenulinkdisplayed=true;
	for(WebElement menulinks:topbarmenulinks) {
		if(menulinks.isDisplayed()) {
			ismenulinkdisplayed=true;
		}
		else {
			ismenulinkdisplayed= false;
			break;
		}
		
	}
	return ismenulinkdisplayed;
}

@FindBy(xpath="//div//label//span")
List<WebElement> listofvendors;

@FindBy(xpath="//span[text()='Samsung']")
WebElement samsunglink;

@FindBy(xpath="//div//p[contains(text(),'Galaxy')]")
List<WebElement> samsungphoneslist;

@FindBy(xpath="//span[text()='Apple']")
WebElement applelink;

@FindBy(xpath="//input[@placeholder='Search']")
WebElement searchtab;


@FindBy(xpath="//div[@id=1]//div[4]")
WebElement addtocartiphone12;

@FindBy(className="buy-btn")
WebElement checkout;

@FindBy(id="orders")
WebElement orderslink;

@FindBy(xpath="//div[@id=\"1\"]//button")
WebElement favoritesbutton;

@FindBy(id="favourites")
WebElement clickfavoriteslink;



public String getusertagname() {
	return usertagname.getText();
}



public boolean Vendornamelist() {
	boolean vendors=true;
	for(WebElement vendornames:listofvendors) {
		if(vendornames.isDisplayed()) {
			vendors=true;
		}
		else {
			vendors=false;
			break;
		}
	}
	return vendors;
	
}

public void clicksamsunglink() {
	samsunglink.click();
}

public boolean listofsamsungphones() {
	boolean issamsungphonesdisplayed = true;
	
	for(WebElement samsunglist:samsungphoneslist) {
		
		if(samsunglist.isDisplayed()) {
			
			issamsungphonesdisplayed=true;
		}
		else {
			issamsungphonesdisplayed=false;
			break;
		}
	}
	return issamsungphonesdisplayed;
	
}

public void clickapplelink() {
	applelink.click();
}

public boolean searchtabdisplay() {
	return searchtab.isDisplayed();
}

public void clickaddtocartiphone12() {
	addtocartiphone12.click();
}

public void clickcheckout() {
	checkout.click();
	
}

public void clickorderslink() {
	orderslink.click();
}

public void clickfavoritesbutton() {
	favoritesbutton.click();
}

public void clickfavoriteslink() {
	clickfavoriteslink.click();
}


}
