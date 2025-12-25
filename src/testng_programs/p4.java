package testng_programs;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class p4 {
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


@Test
public void actiLoginscript()
{
	driver.get("https://demo.actitime.com/login.do");
	   
	   driver.findElement(By.name("username")).sendKeys("admin");
	   driver.findElement(By.name("pwd")).sendKeys("manager");
	   driver.findElement(By.id("loginButton")).click();
	
}

@Test
public void fbLoginscript()
{
	driver.get("https://www.facebook.com");
	   driver.findElement(By.cssSelector("input[id='email']")).sendKeys("abcde"); //type html there and ctrl+f="input[tabindex='1'] press this
	   driver.findElement(By.cssSelector("input[id='pass']")).sendKeys("12345");
	   driver.findElement(By.cssSelector("input[name='login']")).click(); 	

}
}