package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage extends Basepage {
	 private WebDriver driver;

	    // Locators
	    private By usernameField = By.name("username");
	    private By passwordField = By.name("password");
	    	 By submitButton = By.id("submit");
	    private By successMessage = By.xpath("//h1[text()='Logged In Successfully']");
	      By logout = By.cssSelector("//body[1]/div[2]/div[1]/div[1]/table[1]/tbody[1]/tr[2]/td[1]");
	   

	   /* public LoginPage(WebDriver driver) {
	    	this.driver = driver;
		}*/

		

		public LoginPage(WebDriver driver , WebDriverWait wait) {
			// TODO Auto-generated constructor stub
			super(driver, wait);
			 this.driver = driver;
		        this.wait = wait;
		}



		// Actions
	    public void enterUsername(String username) {
	        driver.findElement(usernameField).sendKeys(username);
	    }

	    public void enterPassword(String password) {
	        driver.findElement(passwordField).sendKeys(password);
	    }

	    public void clickLogin() {
	        driver.findElement(submitButton).click();
	    }

	    public boolean isLoginSuccessful() {
	        return driver.findElement(successMessage).isDisplayed();
	    }
	    	public void clicklogout() {
			driver.findElement(logout).click();

	
	    		}
		public void clearFields() {
			// TODO Auto-generated method stub
			
			 driver.findElement(usernameField).clear();
    driver.findElement(passwordField).clear();
driver.findElement(usernameField).clear();
		}
//return driver;
}
