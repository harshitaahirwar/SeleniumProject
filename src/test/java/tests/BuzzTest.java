package tests;

import java.time.Duration;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import Pages.BuzzPage;
import Pages.LoginPage;
import base.BaseTest;

public class BuzzTest extends BaseTest {
	
	@Test
	public void verifyBuzzMenuClick() {
		 driver.get("https://opensource-demo.orangehrmlive.com/");
			LoginPage login = new LoginPage(driver);
		    login.login("Admin", "admin123");		    
		    BuzzPage buzzpage=new BuzzPage(driver);
		    buzzpage.clickBuzzMenu();
		    String actualUrl = driver.getCurrentUrl();

		    Assert.assertTrue(actualUrl.contains("viewBuzz"),
		            "Buzz page not loaded");


		
	}
	
	 @Test
	    public void verifyBuzzPost() {
		 driver.get("https://opensource-demo.orangehrmlive.com/");
			LoginPage login = new LoginPage(driver);
	       

	        login.login("Admin", "admin123");

	        BuzzPage buzz = new BuzzPage(driver);

	        buzz.clickBuzzMenu();

	        Assert.assertTrue(buzz.isBuzzPageLoaded());

	        String msg = "Hello OrangeHRM";

	        buzz.createPost(msg);
	        

	       

	        Assert.assertTrue(buzz.getLatestPostText().contains(msg));
	    }
	

}
