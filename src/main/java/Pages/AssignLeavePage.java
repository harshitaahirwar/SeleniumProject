package Pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AssignLeavePage {
	
	WebDriver driver;
	
	 @FindBy(xpath = "//h6[text()='Assign Leave']")
	 WebElement assignLeaveHeader;
	 
	 
	 
	 @FindBy(xpath = "//a[@href='/web/index.php/dashboard/index']")
	 WebElement dashboardMenu; 
	 
	 
	 public AssignLeavePage(WebDriver driver) {
	        this.driver = driver;
	        PageFactory.initElements(driver, this);
	    }
	 
	 
	 public boolean isAssignLeavePageLoaded() {
	        try {
	            new WebDriverWait(driver, Duration.ofSeconds(10))
	                    .until(ExpectedConditions.visibilityOf(assignLeaveHeader));
	            return assignLeaveHeader.isDisplayed();
	        } catch (Exception e) {
	            return false;
	        }
	    }
	 
	 
	 public DashBoardPage goToDashboard() {
	        new WebDriverWait(driver, Duration.ofSeconds(10))
	                .until(ExpectedConditions.elementToBeClickable(dashboardMenu))
	                .click();

	        return new DashBoardPage(driver);
	    }
	 

}
