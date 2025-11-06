package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SignInPage {
	
	public SignInPage(WebDriver driver) {
		
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(id="signin")
	WebElement signinlink;
	
	@FindBy(xpath="//*[@id=\"username\"]/div/div[1]")
	WebElement usernamefield;
	
	@FindBy(id="react-select-2-option-0-0")
	WebElement usernametext;
	
	@FindBy(xpath="//*[@id=\"password\"]/div/div[1]")
	WebElement passwordfield;
	
	@FindBy(id="react-select-3-option-0-0")
	WebElement passwordtext;
	
	@FindBy(id="login-btn")
	WebElement loginbutton;
	
	public void clicksignin() {
		signinlink.click();
	}
	
	public void clickusername() {
		usernamefield.click();
	}
	
	public void clickusernametext() {
		 usernametext.click();;
		
	}
	
	public String getusernametext() {
		 return usernametext.getText();
		
		
	}
	
	public void clickpassword() {
		passwordfield.click();
	}
	
	public void clickpasswordtext() {
		passwordtext.click();
	}
	
	public void clickloginbutton() {
		loginbutton.click();
	}

}
