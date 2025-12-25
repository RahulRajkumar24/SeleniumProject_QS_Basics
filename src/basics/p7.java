package basics;

import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class p7 {
	
	
		 
	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver","./drivers/chromedriver.exe");
		
	WebDriver driver = new ChromeDriver(); // launch the chrome browser
			
			driver.get("https://www.flipkart.com");// fetches the web app
			Thread.sleep(1000);
            driver.navigate().to("https://www.facebook.com");
			
            driver.navigate().back();
            driver.navigate().forward();
            driver.navigate().refresh();
            
            
            Thread.sleep(1000);
			
			
	        
	}
	
}



