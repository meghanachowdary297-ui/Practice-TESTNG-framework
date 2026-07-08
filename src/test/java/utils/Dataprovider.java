package utils;

import org.testng.annotations.DataProvider;

public class Dataprovider {


	    @DataProvider(name = "loginData")
	    public Object[][] getLoginData() {

	        return new Object[][] {
	            // username , password , expectedResult
	            { "student", "Password123", true },   // valid
	            { "student1", "Password123", false }, // invalid username
	            { "student", "wrongPass", false },    // invalid password
	            { "", "", false }                      // blank
	        };
	    }
	}


