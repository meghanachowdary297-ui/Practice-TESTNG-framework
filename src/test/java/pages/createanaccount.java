package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

import base.testbase;

public class createanaccount  {
	private WebDriver driver;

	public createanaccount(WebDriver driver) {
		// TODO Auto-generated constructor stub
		this.driver =driver;
	}

	
	
	By gender = By.xpath("//input[@id='id_gender1'][1]");
	By firstname =By.id("customer_firstname");
	By lastname =By.id("customer_lastname");
	By password = By.id("passwd");
	By datedays = By.id("uniform-days");
	By datemonths = By.name("months");
	By dateyear = By.id("uniform-years");
	// Click gender radio button
	public void selectGender() {
	    driver.findElement(gender).click();
	}

	// Enter first name
	public void enterFirstName(String firstName) {
	    driver.findElement(firstname).clear();
	    driver.findElement(firstname).sendKeys(firstName);
	}

	// Enter last name
	public void enterLastName(String lastName) {
	    driver.findElement(lastname).clear();
	    driver.findElement(lastname).sendKeys(lastName);
	}

	// Enter password
	public void enterPassword(String pwd) {
	    driver.findElement(password).clear();
	    driver.findElement(password).sendKeys(pwd);
	}

	// Select date of birth - Day
	public void selectDOBDay(String day) {
	    Select selectDay = new Select(driver.findElement(datedays));
	    selectDay.selectByVisibleText(day);
	}

	// Select date of birth - Month
	public void selectDOBMonth(String month) {
	    Select selectMonth = new Select(driver.findElement(datemonths));
	    selectMonth.selectByVisibleText(month);
	}

	// Select date of birth - Year
	public void selectDOBYear(String year) {
	    Select selectYear = new Select(driver.findElement(dateyear));
	    selectYear.selectByVisibleText(year);
	}

	// Fill complete registration form
	
	
	
	

}
