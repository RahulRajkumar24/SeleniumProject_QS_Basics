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

public class adduser_scriptNew {

	

	public static void main(String[] args) throws AWTException, InterruptedException {
   System.setProperty("webdriver.chrome.driver", "./drivers/chromedriver.exe");
		
   WebDriver driver = new ChromeDriver();
   driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		
   driver.get("https://demo.actitime.com/login.do");
 
   
   //login
   actitimeLogin_page ob1=new actitimeLogin_page();
   ob1.username.sendKeys("admin");
   ob1.password.sendKeys("manager");
   ob1.loginButton.click();
  
  
   //click on user
   actitimeEnterTimeTrack_page ob2= new actitimeEnterTimeTrack_page(driver);
   ob2.users.click();
   
   //click on new user
   actitimeUsersList_page ob3= new actitimeUsersList_page(driver);
   ob3.newUser.click();
   
   Thread.sleep(2000);
   
   //create new user
   addUser_page ob4=new addUser_page(driver);
   ob4.firstName.sendKeys("Deepa");
   ob4.lastName.sendKeys("Sannidhi");
   ob4.email.sendKeys("deepasannidhi@gmail.com");
   ob4.save.click();
	}
   public adduser_scriptNew(WebDriver driver) {
		
	   PageFactory.initElements(driver, this);// TODO Auto-generated constructor stub
	   {
	  
	}   
   }
   }

 
   
	

   

  
