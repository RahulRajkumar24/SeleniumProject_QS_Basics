package basics;    //1/12/2021

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class actiTime {

	public static void main(String[] args) {
		 System.setProperty("webdriver.chrome.driver","./drivers/chromedriver.exe");
		   WebDriver driver = new ChromeDriver();
		   driver.get("https://demo.actitime.com/login.do");
		   
		   WebElement username=driver.findElement(By.id("email"));
		   username.sendKeys("admin");
		   
		   WebElement password=driver.findElement(By.id("pass"));
		   password.sendKeys("manager");
		   
		   WebElement loginButton=driver.findElement(By.id("login"));
           loginButton.click();
	}
		   
	}


