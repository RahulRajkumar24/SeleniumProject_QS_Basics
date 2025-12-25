package testng_programs; //3/01/2022

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class p3 {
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
		   driver.findElement(By.id("loginButton")).sendKeys(Keys.ENTER);
		   driver.close();
		 
	}
	
	@Test
	public void fbLoginscript()
	{
		 System.setProperty("webdriver.chrome.driver","./drivers/chromedriver.exe");
		   WebDriver driver = new ChromeDriver();
		   driver.get("https://www.facebook.com");
		   driver.findElement(By.cssSelector("input[id='email']")).sendKeys("abcde"); //type html there and ctrl+f="input[tabindex='1'] press this
		   driver.findElement(By.cssSelector("input[id='pass']")).sendKeys("12345");
		   driver.findElement(By.cssSelector("input[name='login']")).click(); //type html there and ctrl+f="input[tabindex='1'] press this
	       driver.close();			 
	}
	



}
