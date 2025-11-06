package base;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import io.github.bonigarcia.wdm.WebDriverManager;
import utility.BrowserFactory;
import utility.ConfigReader;

public class BaseTest {

	protected WebDriver driver;
	
@BeforeClass
public void setup() throws IOException {
	
	// driver=BrowserFactory.initDriver("edge");
	
	 ConfigReader.readconfig();
	 String browservalue=ConfigReader.getPropertyValue("browser");
	 driver=BrowserFactory.initDriver(browservalue);
	 driver.manage().window().maximize();
	 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	 driver.get("https://bstackdemo.com/signin");
	
}

@AfterClass
public void closing() {
	driver.close();
}

}
