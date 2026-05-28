package base;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import io.github.bonigarcia.wdm.WebDriverManager;
import utilities.propertiesutility;

public class testbase {
	    protected WebDriver driver;

	    @BeforeSuite
	    public void setUp() {

	        WebDriverManager.chromedriver().setup();
	        driver = new ChromeDriver();

	        driver.manage().window().maximize();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

	       // String url = proper;
			driver.get(propertiesutility.getProperty("url"));
	    }

	    @AfterSuite
	    public void tearDown() {

	        if(driver != null) {
	            driver.quit();
	        }
	    }

	    public WebDriver getDriver() {
	        return driver;
	    }
	}

