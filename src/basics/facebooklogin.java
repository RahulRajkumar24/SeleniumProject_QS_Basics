package basics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class facebooklogin {

	public static void main(String[] args) {
		 System.setProperty("webdriver.chrome.driver","./drivers/chromedriver.exe");
		   WebDriver driver = new ChromeDriver();
		   driver.get("https://www.facebook.com");
		   
		   WebElement username=driver.findElement(By.id("email"));
		   username.sendKeys("abcde");
		   
		   WebElement password=driver.findElement(By.id("pass"));
		   password.sendKeys("12345");
		   
		   WebElement loginbutton=driver.findElement(By.id("login"));
           //loginButton.click();
		   loginbutton.submit();
	}
	
		   
	}


