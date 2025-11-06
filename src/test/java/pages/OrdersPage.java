package pages;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OrdersPage {
	public OrdersPage(WebDriver driver) {
		
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(xpath="//div[@class='a-box-inner']")
	List<WebElement> orderrow;
	
	@FindBy(xpath="//a//img")
	WebElement homebutton;

	public int placeorderrow() {
		return orderrow.size();
		
	}
	public void clickhomebutton() {
		homebutton.click();
	}
}
