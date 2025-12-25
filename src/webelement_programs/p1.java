package webelement_programs; //new package 10/12/2021

import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class p1{
	
	
		 
	public static void main(String[] args)  {
	System.setProperty("webdriver.chrome.driver","./drivers/chromedriver.exe");
		
	WebDriver driver = new ChromeDriver(); // launch the chrome browser
			
			driver.get("https://www.actiTime.com");// fetches the web app
	        WebElement un=driver.findElement(By.name("username"));
	        WebElement pw=driver.findElement(By.name("pwd"));
	        
	       
	       
	      
   		int h1 = un.getSize().getHeight();
	       int w1 = un.getSize().getWidth();
	       
	       int h2 = pw.getSize().getHeight();
	       int w2 = pw.getSize().getWidth();
	
	       if(h1==h2&&w1==w2)
	
		System.out.println("Same Dimension");
		else
		System.out.println("different dimension");
	}
	}
