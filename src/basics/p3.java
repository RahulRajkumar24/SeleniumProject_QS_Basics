package basics; // program to close all the child windows (use gettitle method)

import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class p3 {
	
	
		 
	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver","./drivers/chromedriver.exe");
		
	WebDriver driver = new ChromeDriver(); // launch the chrome browser
			
			driver.get("https://www.naukri.com");// fetches the web app
			String handle = driver.getWindowHandle();
			System.out.println(handle);
			Set<String> handles = driver.getWindowHandles();
			System.out.println(handles);
			for(String lv:handles)
			{ //switch the control from one window to another
			driver.switchTo().window(lv);
			String title = driver.getTitle();
			System.out.println(title);
			if(!title.contains("Naukri"))
			{
				driver.close();
			}
			
			 
			Thread.sleep(1000);
	}
	}

}


