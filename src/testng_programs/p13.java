package testng_programs;

import java.util.Set;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class p13 {
	@Test
	public void actiLoginscript() throws InterruptedException
	{
		System.setProperty("webdriver.chrome.driver","./drivers/chromedriver.exe");
		   WebDriver driver = new ChromeDriver();
		   
		   driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS);
		   Set<String> handles = driver.getWindowHandles();
		   if(handles.size()>0)
		   {
			   System.out.println("Browser is launched");
		   }
		   else
		   {
			   System.out.println("Browser is not launched");
			   Assert.fail();
		   }
		   
		   driver.get("https://demo.actitime.com/login.do");
		   Assert.assertEquals(driver.getTitle(),"actiTIME - Login");
		
		   WebElement text = driver.findElement(By.id("headerContainer"));
		   Assert.assertTrue(text.isDisplayed());
		   
		   WebElement checkbox = driver.findElement(By.id("keepMeLoggedInSection"));
		   Assert.assertTrue(checkbox.isDisplayed());
	
}
}