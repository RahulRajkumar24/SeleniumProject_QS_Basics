package actions_programs;  //25/12/2021

import java.awt.AWTException;
import java.awt.Robot;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class p2 {

	public static void main(String[] args) throws AWTException {
   System.setProperty("webdriver.chrome.driver", "./drivers/chromedriver.exe");
		
   WebDriver driver = new ChromeDriver();
		
   driver.get("file:///G:/Selenium%20web%20programs/doubleclick.html");

   WebElement element = driver.findElement(By.
	xpath("//button[text()='Double-click me']"));

   Actions a=new Actions(driver);
   a.doubleClick(element).perform();
 
	}

}
