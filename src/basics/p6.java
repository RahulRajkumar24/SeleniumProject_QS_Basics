package basics;

import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class p6 {
	
	
		 
	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver","./drivers/chromedriver.exe");
		
	WebDriver driver = new ChromeDriver(); // launch the chrome browser
			
			driver.get("https://www.facebook.com");// fetches the web app
            driver.manage().window().maximize();// to maximize the window using maximize() method
            driver.manage().window().fullscreen();
			 Thread.sleep(1000);
			
			driver.quit();
	        
	}
	
}



