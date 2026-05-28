package tests;

import base.testbase;
import pages.createanaccount;

public class createaccounttest extends testbase
{
	createanaccount ca= new createanaccount(driver);
    ca.selectGender();
    ca.enterFirstName("John");
    ca.enterLastName("Doe");
    ca.enterPassword("Test@123");
    ca.selectDOBDay("15");
    ca.selectDOBMonth("May");
    ca.selectDOBYear("1990");
}

