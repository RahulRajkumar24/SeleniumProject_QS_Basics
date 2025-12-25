package basics;  //  6/12/2021

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class actiTime_login2usingxpath {

	public static void main(String[] args) {
		 System.setProperty("webdriver.chrome.driver","./drivers/chromedriver.exe");
		   WebDriver driver = new ChromeDriver();
		   driver.get("https://demo.actitime.com/login.do");
		   
		   driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys("admin"); // go to actiTime login page
		   driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("manager");
		   driver.findElement(By.xpath("//a[@id='loginButton']")).click();
		   
		   	   
           
	}
		   
	}


