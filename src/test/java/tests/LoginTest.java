package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import Pages.LoginPage;
import base.BaseTest;

public class LoginTest extends  BaseTest{
	
	@Test
	public void validLoginTest() {
		 driver.get("https://opensource-demo.orangehrmlive.com/");
		
		LoginPage loginpage=new LoginPage(driver);
		loginpage.login("Admin", "admin123");
		
		
		Assert.assertTrue(driver.getCurrentUrl().contains("dashboard"));
		
		
	}

}
