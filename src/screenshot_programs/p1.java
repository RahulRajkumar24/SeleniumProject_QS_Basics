package screenshot_programs; //screenshot interface method 15/12/2021

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Set;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.v85.domsnapshot.model.TextBoxSnapshot;


public class p1{
	
	
		 
	public static void main(String[] args) throws InterruptedException, IOException  {
	System.setProperty("webdriver.chrome.driver","./drivers/chromedriver.exe");
		
	WebDriver driver = new ChromeDriver(); // launch the chrome browser
			
	driver.get("https:www.facebook.com");// fetches the web app
    TakesScreenshot t = (TakesScreenshot) driver;
    
      File src = t.getScreenshotAs(OutputType.FILE);
      File dest = new File("./screenshot/p1.png");
      
      FileUtils.copyFile(src, dest);
    
    
	}
	}