package Pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BuzzPage {
	
	WebDriver driver;
	
	 @FindBy(xpath = "//a[contains(@href,\"buzz/viewBuzz\")]")
	    WebElement buzzMenu;
	
	  @FindBy(xpath="//h6[text()='Buzz']")
	 WebElement buzzHeader;
	  
	  
	    @FindBy(xpath = "//textarea[@placeholder=\"What's on your mind?\"]")
	    WebElement postTextBox; 
	    
	    
	    @FindBy(xpath = "//button[normalize-space()='Post']")
	    WebElement postBtn;
	    
	    @FindBy(xpath = "(//p[contains(@class,\"orangehrm-buzz-post-body\")][1])[1]")
	    WebElement latestPost;
	  
	public BuzzPage(WebDriver driver) {
		this.driver= driver;
	    PageFactory.initElements(driver, this);
	}
	
	
	
	
	 public void clickBuzzMenu() {

	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	        wait.until(ExpectedConditions.visibilityOf(buzzMenu));

	        buzzMenu.click();
	    }
	 
	 
	   public boolean isBuzzPageLoaded() {

	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	        wait.until(ExpectedConditions.visibilityOf(buzzHeader));

	        return buzzHeader.isDisplayed();
	    }
	   
	   
	   public void createPost(String message) {

	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	        wait.until(ExpectedConditions.visibilityOf(postTextBox));

	        postTextBox.sendKeys(message);
	        
	        wait.until(ExpectedConditions.elementToBeClickable(postBtn));

	        postBtn.click();
	    }
	   
	   
	   public String getLatestPostText() {

	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	        wait.until(ExpectedConditions.visibilityOf(latestPost));
	       

	        return latestPost.getText();
	    }
	

}
