package GITHUB;

import io.github.bonigarcia.wdm.WebDriverManager;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

@Test
public class App {

    public void openGithubSignup() throws InterruptedException {
        System.out.println("Opening GitHub signup in Chrome...");

        WebDriverManager.chromedriver().setup();

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");

        WebDriver MB = new ChromeDriver(options);
        MB.get("https://github.com/signup");
        WebDriverWait wait=new WebDriverWait(MB, java.time.Duration.ofSeconds(10));
        By emaillocator = By.id("email");
        wait.until(ExpectedConditions.visibilityOfElementLocated(emaillocator)).sendKeys("meghanachowdary2971");
       // MB.quit();
        By PASSWORD = By.id("password");
        wait.until(ExpectedConditions.visibilityOfElementLocated(PASSWORD)).sendKeys("meghana297#");
        By USERNAME = By.id("login");
        wait.until(ExpectedConditions.visibilityOfElementLocated(USERNAME)).sendKeys("m297111");
        By DROPDOWN=By.id("country-dropdown-panel-button");
        wait.until(ExpectedConditions.visibilityOfElementLocated(DROPDOWN)).click();
        By DROPDOWN1=By.id("country-dropdown-panel-filter");
       WebElement dp= wait.until(ExpectedConditions.visibilityOfElementLocated(DROPDOWN1));
       
        
       /* By dropdownoption= By.xpath("//span[contains(text(),'ALbania')]/..");
        act.moveToElement(wait.until(ExpectedConditions.elementToBeClickable(dropdownoption))).click().perform();
        ((WebElement) dropdownoption).sendKeys(Keys.ARROW_DOWN);
		((WebElement) dropdownoption).sendKeys(Keys.ENTER);*/
     /*   By filter = By.id("country-dropdown-panel-filter");
        WebElement input = wait.until(
                ExpectedConditions.visibilityOfElementLocated(filter));*/

      dp.sendKeys("Albania");
        Thread.sleep(1000);
        dp.sendKeys(Keys.ARROW_DOWN);
        dp.sendKeys(Keys.ENTER);
    
       
        
      //  user_signup[marketing_consent]
        		By checkbox= By.id("user_signup[marketing_consent]");
        wait.until(ExpectedConditions.visibilityOfElementLocated(checkbox)).click();
        MB.close();
        
    }
        
          
}