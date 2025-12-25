package synchronization_programs;    //16/12/2021 implicit synchornization

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class p2 {

	public static void main(String[] args) {
		 System.setProperty("webdriver.chrome.driver","./drivers/chromedriver.exe");
		   WebDriver driver = new ChromeDriver();
		    
		   
		   
		   driver.get("https://demo.actitime.com/login.do");
		   
		   driver.findElement(By.id("username")).sendKeys("admin");
		   String loginPageTitle = driver.getTitle();
	       System.out.println(loginPageTitle);
		
	       driver.findElement(By.id("password")).sendKeys("manager");
		   
		   driver.findElement(By.id("loginButton")).click();
		
		   String landingPageTitle = driver.getTitle();
		   System.out.println(landingPageTitle);
	      
		    driver.findElement(By.xpath("//a[@class='content users']")).click();
	
	}
		   
	}



