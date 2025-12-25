package popup_programs; 

import java.io.IOException;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class p7 {
	
	
		 
	public static void main(String[] args) throws InterruptedException, IOException {
		System.setProperty("webdriver.chrome.driver","./drivers/chromedriver.exe");
		
	WebDriver driver = new ChromeDriver(); // launch the chrome browser
			
			driver.get("https://www.naukri.com");// fetches the web app
			handlewindows(driver);
			driver.findElement(By.id("wdgt-file-upload")).click();
			Runtime.getRuntime().exec("./uploadcv/popup.exe");
			
	}
	 private static void handlewindows(WebDriver driver) throws InterruptedException {
	
			String handle = driver.getWindowHandle();
			
			Set<String> handles = driver.getWindowHandles();
						String mainhandle = null;
						for(String lv:handles)
			{
			driver.switchTo().window(lv);
			
			if(!mainhandle.equals(lv))
			
				driver.close();
			
			
			 
			Thread.sleep(1000);
	}
						driver.switchTo().window(mainhandle);
	}
}


