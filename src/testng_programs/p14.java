package testng_programs;

import java.util.Set;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class p14 {
	@Test
	public void actiLoginscript() throws InterruptedException
	{
		System.setProperty("webdriver.chrome.driver","./drivers/chromedriver.exe");
		   WebDriver driver = new ChromeDriver();
		   
		   driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS);
   
		   driver.get("https://demo.actitime.com/login.do");
		   SoftAssert s = new SoftAssert();
		   s.assertEquals(driver.getTitle(),"actiTIME - Login");
		   driver.findElement(By.name("username")).sendKeys("admin");
		   driver.findElement(By.name("pwd")).sendKeys("manager");
		   driver.findElement(By.id("loginButton")).sendKeys(Keys.ENTER);
		   Thread.sleep(3000);
		   s.assertEquals(driver.getTitle(), "actiTIME - Enter Time-Track");
		   s.assertAll();
}
}


