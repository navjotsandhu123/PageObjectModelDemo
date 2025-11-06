package pages;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class FavoritesPage {
	
	public FavoritesPage(WebDriver driver) {
		
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(xpath="//div[@id=\"1\"]")
	List<WebElement> favoritesrow;
	
	public int favoritesrowsize() {
		return favoritesrow.size();
	}

}
