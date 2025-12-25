package pom_scripts;  //25/12/2021 

import java.awt.AWTException;
import java.awt.Robot;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import pages.actitimeLogin_page;
import pages.actitimeLogin_pageNew;

public class login_scriptNew {

	public static void main(String[] args) throws AWTException {
   System.setProperty("webdriver.chrome.driver", "./drivers/chromedriver.exe");
		
   WebDriver driver = new ChromeDriver();
		
   driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);

  driver.get("https://demo.actitime.com/login.do");
 
  actitimeLogin_pageNew ob1=new actitimeLogin_pageNew(driver);
  ob1.setUserName("admin");
  ob1.setPassword("manager");
  ob1.clickLogin();
  
	}
}
