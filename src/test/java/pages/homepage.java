package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import base.testbase;

public class homepage {
	 private WebDriver driver;

	    public homepage(WebDriver driver) {
	    	this.driver = driver;
	    	
		// TODO Auto-generated constructor stub
	}
	    By Signin =By.xpath("//a[@class='login']");
	    By Emailaddress= By.xpath("//input[contains(@name,'email_create')]");
	    By CreateAccount =By.xpath("//button[@id='SubmitCreate']");
	    
	    public void signin() {
	    	driver.findElement(Signin).click();
	    }
	    public void Emailaddress(String Email) {
	    	driver.findElement(Emailaddress).sendKeys(Email);
	    }
	    public createanaccount createAccount() {
	    	driver.findElement(CreateAccount).click();
	    
	    	  return new createanaccount(driver);
	    }

}
