package basics;  //  2/12/2021

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class actiTime_login1 {

	public static void main(String[] args) {
		 System.setProperty("webdriver.chrome.driver","./drivers/chromedriver.exe");
		   WebDriver driver = new ChromeDriver();
		   driver.get("https://demo.actitime.com/login.do");
		   
		   driver.findElement(By.name("username")).sendKeys("admin");
		   driver.findElement(By.name("pwd")).sendKeys("manager");
		   driver.findElement(By.id("loginButton")).sendKeys(Keys.ENTER);
		   String actualLandingpageTitle= driver.getTitle();
		   String expectedLandingpageTitle="actiTIME - Login"; //validation to check login
		   if(actualLandingpageTitle.equals(expectedLandingpageTitle))
			   System.out.println("pass: login");
		   else
		   
		      System.out.println("Fail:login");
		  
		   
		   
           
	}
		   
	}


