package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.Basetest;
//import pages.LoginPage;
import pages.LoginPage;
import utils.Dataprovider;

public class logintest extends Basetest {
	

    @Test
    public void validLoginTest() {

        LoginPage loginPage = new LoginPage(driver,wait);

        loginPage.enterUsername("student");
        loginPage.enterPassword("Password123");
        loginPage.clickLogin();

        Assert.assertTrue(
                loginPage.isLoginSuccessful(),
                "Login failed for valid credentials"
        );
    }
   
        

}
