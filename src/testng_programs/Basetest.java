package testng_programs; //5/1/2022

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Basetest {
	WebDriver driver;
	@BeforeMethod
	public void precondition()
	{
		System.setProperty("webdriver.chrome.driver","./drivers/chromedriver.exe");
		  driver= new ChromeDriver();
		    
		  driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS);
		
	}
	@AfterMethod
	public void postcondition()
	{
	    driver.close();
	}
}


