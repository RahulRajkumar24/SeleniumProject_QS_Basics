package pom_scripts;  //28/12/2021 

import java.awt.AWTException;
import java.awt.Robot;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;

import pages.actitimeEnterTimeTrack_page;
import pages.actitimeLogin_page;
import pages.actitimeUsersList_page;
import pages.addUser_page;
import pages.initialisePages;

public class adduser_script {

	

	public static void main(String[] args) throws AWTException, InterruptedException {
   System.setProperty("webdriver.chrome.driver", "./drivers/chromedriver.exe");
		
   WebDriver driver = new ChromeDriver();
   driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		
   driver.get("https://demo.actitime.com/login.do");
 
   initialisePages pages=new initialisePages(driver);
   pages.actitimeLogin.login("admin", "manager");
   pages.actitimeEnter.clickUser();
   pages.Userlist.clickNewUser();
   Thread.sleep(2000);
   pages.addUser.createUser("deepa", "sannidhi", "deepasannidhi@gmail.com");
	}
	
	public void adduser_script(WebDriver driver) {
	   PageFactory.initElements(driver, this);// TODO Auto-generated constructor stub
	   {
	  
	}   
	}
}
   

 
   
	

   

  
