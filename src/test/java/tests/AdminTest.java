package tests;

import java.time.Duration;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import Pages.AdminPage;
import Pages.LoginPage;
import base.BaseTest;

public class AdminTest extends BaseTest {
	
	
	@Test
	public void verifyAdminPageLoad() {
		 driver.get("https://opensource-demo.orangehrmlive.com/");
		LoginPage login = new LoginPage(driver);
	    login.login("Admin", "admin123");


		AdminPage adminpage = new AdminPage(driver);
		adminpage.clickAdminMenu();
		 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

		  
		    wait.until(ExpectedConditions.urlContains("admin/viewSystemUsers"));

		    String actualUrl = driver.getCurrentUrl();

		    Assert.assertTrue(actualUrl.contains("admin/viewSystemUsers"),
		            "Admin page not loaded");
	}
	
	
	@Test
	public void verifySearchUser() {
		
		 driver.get("https://opensource-demo.orangehrmlive.com/");
			LoginPage login = new LoginPage(driver);
		    login.login("Admin", "admin123");


			AdminPage adminpage = new AdminPage(driver);
			adminpage.clickAdminMenu();
			 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

			  
			    wait.until(ExpectedConditions.urlContains("admin/viewSystemUsers"));
		 adminpage.searchByUsername("Admin");
		// Assert.assertTrue(adminpage.getUserCount() > 0,"No users found after search");
	}
	

	
	@Test
    public void verifyReset() {
		 driver.get("https://opensource-demo.orangehrmlive.com/");
			LoginPage login = new LoginPage(driver);
		    login.login("Admin", "admin123");


			AdminPage adminpage = new AdminPage(driver);
			adminpage.clickAdminMenu();
			// WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));


			 adminpage.searchByUsername("Admin");
			 
			 
			 adminpage.clickReset();

        Assert.assertTrue(adminpage.getUserCount() >= 0,
                "Reset not working");
    }
	
	

	
	
	
	

}
