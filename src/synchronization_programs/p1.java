package synchronization_programs;    //16/12/2021 synchornization

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class p1 {

	public static void main(String[] args) {
		 System.setProperty("webdriver.chrome.driver","./drivers/chromedriver.exe");
		   WebDriver driver = new ChromeDriver();
		    
		   driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS);
		   
		   driver.get("https://demo.actitime.com/login.do");
		   
		   driver.findElement(By.id("username")).sendKeys("admin");
		   
		   driver.findElement(By.id("pwd")).sendKeys("manager");
		   
		   driver.findElement(By.id("loginButton")).click();

	      
		    driver.findElement(By.xpath("//a[@class='content users']")).click();
	
	}
		   
	}


