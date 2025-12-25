 package synchronization_programs;    //17/12/2021 synchornization 

import java.util.concurrent.TimeUnit;
import java.util.function.Function;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.google.auto.common.Visibility;

public class p5 {

	private static final Function ExcpectedConditions = null;

	public static void main(String[] args) {
		 System.setProperty("webdriver.chrome.driver","./drivers/chromedriver.exe");
		   WebDriver driver = new ChromeDriver();
		   WebDriverWait wait=new WebDriverWait(driver, 10);
		    
		   
		   
		   driver.get("https://demo.actitime.com/login.do");
		   
		   driver.findElement(By.id("username")).sendKeys("admin");
		   String loginPageTitle = driver.getTitle();
	       System.out.println(loginPageTitle);
	       driver.findElement(By.id("pwd")).sendKeys("manager");
	       driver.findElement(By.id("loginButton")).click();
		   
	       
		   wait.until(ExpectedConditions.titleContains("actTime - Enter"));
		
		   
		   wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[@class='content users']")));
		   
		   
		  driver.findElement(By.xpath("//a[@class='content users']")).click();
	
	}
		  
	}



