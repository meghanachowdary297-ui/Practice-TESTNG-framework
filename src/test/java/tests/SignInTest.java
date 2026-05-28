package tests;

import org.testng.annotations.Test;

import base.testbase;
import pages.homepage;

public class SignInTest extends testbase {
	@Test
public void signin(){
	
	homepage hm= new homepage(driver);
	hm.signin();
	hm.Emailaddress("test123@gmail.com");
	hm.createAccount();
}
}
	

