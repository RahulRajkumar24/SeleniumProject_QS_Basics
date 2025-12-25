package testng_programs; //5/1/2022

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class Basetest2 {
	WebDriver driver;
	@BeforeClass
	public void precondition()
	{
		System.setProperty("webdriver.chrome.driver","./drivers/chromedriver.exe");
		  driver= new ChromeDriver();
		    
		  driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS);
		
	}
	@AfterClass
	public void postcondition()
	{
	    driver.close();
	}

@BeforeSuite
public void BeforeSuite()
{
	System.out.println("heyy Suite started executiion");
}

@AfterSuite
public void AfterSuite()
{
	System.out.println("heyy Suite completed execution");
}

}



