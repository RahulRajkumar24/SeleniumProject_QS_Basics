package basics; // program to close all the child windows (witout using gettitle method)

import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class p4 {
	
	
		 
	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver","./drivers/chromedriver.exe");
		
	WebDriver driver = new ChromeDriver(); // launch the chrome browser
			
			driver.get("https://www.naukri.com");// fetches the web app
	
	}
	public static void handlewindows(WebDriver driver) throws InterruptedException
	{
	
			String mainhandle = driver.getWindowHandle();
			
			Set<String> allhandles = driver.getWindowHandles();
			
			for(String lv:allhandles)
			{ 
			driver.switchTo().window(lv);   //switch the control from one window to another
			
			if(mainhandle.equals(lv))
				driver.close();
				
			Thread.sleep(1000);
		
			 }
			driver.switchTo().window(mainhandle);
	}

}



