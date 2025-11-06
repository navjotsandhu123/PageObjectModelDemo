package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CheckoutPage {
	
public CheckoutPage(WebDriver driver) {
		
		PageFactory.initElements(driver, this);
	}

@FindBy(id="firstNameInput")
WebElement firstnamefield;

@FindBy(id="lastNameInput")
WebElement lastnamefield;

@FindBy(id="addressLine1Input")
WebElement addressfield;

@FindBy(id="provinceInput")
WebElement provincefield;

@FindBy(id="postCodeInput")
WebElement postalcodefield;

@FindBy(xpath="//button[text()='Submit']")
WebElement submitbutton;

@FindBy(xpath="//div//legend[@id='confirmation-message']")
WebElement confirmationmessage;

@FindBy(xpath="//button[text()='Continue Shopping »']")
WebElement continueshoppingbutton;

public void enterfirstname() {
	firstnamefield.sendKeys("navjot");
}
public void enterlastname() {
	lastnamefield.sendKeys("kaur");
}
public void enteraddress() {
	addressfield.sendKeys("kpt");
}
public void enterprovince() {
	provincefield.sendKeys("punjab");
}
public void enterpostalcode() {
	postalcodefield.sendKeys("144628");
}
public void clicksubmitbutton() {
	submitbutton.click();
}

public String getconfirmationmessagetext() {
	return confirmationmessage.getText();
}

public void clickcontinueshoppingbutton() {
	continueshoppingbutton.click();
}

}
