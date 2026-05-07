package Pages;

import java.time.Duration;
import java.util.List;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AdminPage {
	
	
	WebDriver driver;
	
	@FindBy(xpath = "//a[contains(@href,'viewAdminModule')]")
	WebElement adminMenu;
	
	@FindBy(xpath="//div[@class='oxd-sidepanel-body']")
     WebElement adminmenulist;
	
	
	 @FindBy(xpath = "//h6[text()='Admin']")
	 WebElement adminHeader;

	 @FindBy(xpath = "//label[text()='Username']/following::input[1]")
	WebElement usernameInput;
	 
	 
	  @FindBy(xpath = "//div[@class=\"oxd-form-actions\"]/child::button[2]")
	    WebElement searchBtn;
	  
	   @FindBy(xpath = "//div[@class='oxd-form-actions']/child::button[1]")
	    WebElement resetBtn;
	   
	   @FindBy(xpath = "//button[contains(@class,'oxd-button oxd-button--medium oxd-button--secondary') and normalize-space()='Add']  ")
	    WebElement addBtn;
	   
	   
	   @FindBy(xpath = "//div[@class='oxd-table-body']")
	    List<WebElement> tableRows;
	   
	   @FindBy(xpath = "//i[contains(@class,'bi-pencil-fill')]")
	    WebElement editIcon;
	   
	   
	   @FindBy(xpath = "//i[contains(@class,'bi-trash')]")
	    WebElement deleteIcon;
	   
	   
	   
	   public AdminPage(WebDriver driver) {
	        this.driver = driver;
	        PageFactory.initElements(driver, this);
	    }
	   
	   public void clickAdminMenu() {

		    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

		    wait.until(ExpectedConditions.visibilityOf(adminMenu));

		    wait.until(ExpectedConditions.elementToBeClickable(adminMenu));

		    adminMenu.click();
		    
		   
		}
	   
	   
	  
	   
	   public boolean isAdminPageLoaded() {
	        try {
	        	
	        	// adminmenu.click();
	          return  new WebDriverWait(driver, Duration.ofSeconds(10))
	                    .until(ExpectedConditions.visibilityOf(adminHeader)).isDisplayed();
	           // return adminHeader.isDisplayed();
	        } catch (Exception e) {
	        	System.out.println("Admin page not loaded: " + e.getMessage());
	            return false;
	        }
	    }
	  
	   
	   
	   public void searchByUsername(String username) {
		   
		   WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

		    wait.until(ExpectedConditions.visibilityOf(usernameInput));

	        usernameInput.clear();
	        usernameInput.sendKeys(username);
	        searchBtn.click();
	    }
	   
	   
	   
	   public void clickReset() {
		   
	        resetBtn.click();
	    }
	   
	   
	   
	   public void clickAddUser() {
//		   WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//		   wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space()='Add']") ));
	        addBtn.click();
	    }
	   
	   
	   public int getUserCount() {
	        return tableRows.size();
	    }

	   
	   
	   public void clickEdit() {
		   
		   editIcon.click();
		   
	   }
	   
	   
	   public void clickDelete() {
	        deleteIcon.click();
	    } 
	 
	 

}
