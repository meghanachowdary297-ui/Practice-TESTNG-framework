package base;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import factory.driverfactory;
import utils.ConfigReader;

public class Basetest {
//	protected WebDriver driver;

   /* @BeforeClass
    public void setUp() {
        driver = driverfactory.getDriver("browser");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }*/
	protected WebDriver driver;
    protected ConfigReader config;

    @BeforeClass
    public void setUp() {

        config = new ConfigReader();

        driver = driverfactory.getDriver(config.getBrowser());
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.get(config.getUrl());
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }

}
}
