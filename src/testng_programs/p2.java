package testng_programs; //3/1/2022

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class p2 {
	
	@Test
	public void actiLoginscript()
	{
		System.setProperty("webdriver.chrome.driver","./drivers/chromedriver.exe");
		   WebDriver driver = new ChromeDriver();
		    
		   driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS);
		   
		   System.setProperty("webdriver.chrome.driver","./drivers/chromedriver.exe");
		   
		   driver.get("https://demo.actitime.com/login.do");
		   
		   driver.findElement(By.name("username")).sendKeys("admin");
		   driver.findElement(By.name("pwd")).sendKeys("manager");
		   driver.findElement(By.id("loginButton")).click();
		 
	}

}
 