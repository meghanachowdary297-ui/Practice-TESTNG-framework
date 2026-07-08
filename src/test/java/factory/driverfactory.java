package factory;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.safari.SafariDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class driverfactory {

	    public static WebDriver getDriver(String browser) {

	        WebDriver driver;

	        if (browser.equalsIgnoreCase("chrome")) {
	            WebDriverManager.chromedriver().setup();
	            driver = new ChromeDriver();

	        } else if (browser.equalsIgnoreCase("safari")) {
	            driver = new SafariDriver();

	        } else {
	            throw new RuntimeException("Browser not supported: " + browser);
	        }

	        return driver;
	    }
	}



