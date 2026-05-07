package Pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DashBoardPage {
	WebDriver driver;
	
	@FindBy(xpath="//h6[@text()='Dashboard']")
	WebElement dashboardHeader;
	
	@FindBy(xpath="//div[contains(@class,'oxd-grid-item oxd-grid-item--gutters orangehrm-dashboard-widget')]")
	List<WebElement> widgets;
	
	@FindBy(xpath="//button[@title='Assign Leave']")
	WebElement quickLaunchAssignLeave;
	
	
	
	public DashBoardPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }
	
	 public boolean isDashboardLoaded() {
		 try {
		 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		   return wait.until(ExpectedConditions.visibilityOf(dashboardHeader)).isDisplayed();
		    
		 }
		 catch(Exception e)
		 {
			 return false;
		 }
		    
		    
	    }
	
	public int getWidgetCount() {
		  WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		    wait.until(ExpectedConditions.visibilityOfAllElements(widgets));
	    return widgets.size();
	}
	
	 public void clickAssignLeave() {
		 
		  WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		    wait.until(ExpectedConditions.visibilityOf(quickLaunchAssignLeave)).click();
		    
		    
	   }
	
	 public void goBack() {
		    driver.navigate().back();
		}
	

}
