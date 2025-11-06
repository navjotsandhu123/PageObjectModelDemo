package utility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BrowserFactory {
	
	static WebDriver driver;
	public static WebDriver initDriver(String browser) {
		
		switch(browser) {
		case "edge" :
			WebDriverManager.edgedriver().setup();
			  driver = new EdgeDriver();
			  break;
			  
		case "chrome":
			  WebDriverManager.chromedriver().setup();
			  driver = new ChromeDriver();
			
		
		
	}
		return driver;

}
}
