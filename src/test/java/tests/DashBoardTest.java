package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import Pages.DashBoardPage;
import Pages.LoginPage;
import base.BaseTest;

public class DashBoardTest extends BaseTest {
	
	@Test
	public void validateDashBoard() {
		 driver.get("https://opensource-demo.orangehrmlive.com/");
		
		LoginPage loginpage=new LoginPage(driver);
		loginpage.login("Admin", "admin123");
		
		DashBoardPage dashboard=new DashBoardPage(driver);
		System.out.println("Count "+dashboard.getWidgetCount());       
		
		dashboard.clickAssignLeave();
		
		Assert.assertTrue(driver.getCurrentUrl().contains("assignLeave"));
		
		dashboard.goBack();
		Assert.assertTrue(driver.getCurrentUrl().contains("dashboard"));
		
	} 
	 

}
