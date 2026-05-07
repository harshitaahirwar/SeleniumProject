package Pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {
	WebDriver driver;
	
	@FindBy(name="username")
	WebElement Username;
	
	@FindBy(name="password")
	WebElement Password;
	
	@FindBy(xpath="//button[@type='submit']")
	WebElement LoginButton;
	
	
	 public LoginPage(WebDriver driver) {
	        this.driver = driver;
	        PageFactory.initElements(driver, this);  
	    }

	
	public void login(String user,String pass) {
		
		   WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		    wait.until(ExpectedConditions.visibilityOf(Username));  

		
		Username.sendKeys(user);
		Password.sendKeys(pass);
		LoginButton.click();
		
		  WebDriverWait wait2 = new WebDriverWait(driver, Duration.ofSeconds(10));

		    wait2.until(ExpectedConditions.urlContains("dashboard"));  


		
	}
	
	
	        

}
