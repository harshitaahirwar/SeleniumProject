package utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DriverFactory {

	
	public static WebDriver initDriver(String browser) {
		
		  if(browser.equalsIgnoreCase("chrome"))
		  {
			  WebDriverManager.chromedriver().setup();
			  return new ChromeDriver();
		  }
		  
		  
		  throw new RuntimeException("Browser not support");
		
		
	}
	
	
	
}
