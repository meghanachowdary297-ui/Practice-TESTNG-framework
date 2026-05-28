package PRACTICEEVERYDAYSELENIUMSCENARIOS;

import java.time.Duration;
import java.util.NoSuchElementException;
import java.util.concurrent.TimeoutException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class LOGIN {
	public static void main(String[] args) throws TimeoutException
	{
	
	WebDriver driver;
	WebDriverManager.chromedriver().setup();
	driver = new ChromeDriver();
	driver.get("https://practicetestautomation.com/practice-test-login/");
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	try {
   WebElement username = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("username")));
   username.sendKeys("student");
	}

	 catch (NoSuchElementException e) {
		    System.out.println("Element not found");
		} catch (Exception e) {
		    System.out.println("General exception: " + e.getMessage());
		}
   WebElement password = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("password")));
  // username.sendKeys("student");
   password.sendKeys("Password123");
   WebElement login = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[@id=\"submit\"]")));
   login.click();
   WebElement message =wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//p[@class='has-text-align-center']")));
  String m = message.getText();
  String o= "Congratulations student. You successfully logged in!";
   if(m.equals(o))
   {
	   System.out.println("loggedin");
	   
   } else 
   {
	   System.out.println("incorrect username");
   }
   WebElement logout=
		   wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[@class='wp-block-button__link has-text-color has-background has-very-dark-gray-background-color']")));
   logout.click();
   driver.close();

	}
//driver.close();
}
