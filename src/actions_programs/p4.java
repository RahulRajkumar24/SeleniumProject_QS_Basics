package actions_programs;  //25/12/2021

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class p4 {

	public static void main(String[] args) throws AWTException {
   System.setProperty("webdriver.chrome.driver", "./drivers/chromedriver.exe");
		
   WebDriver driver = new ChromeDriver();
		
  driver.get("https://www.facebook.com");
  

   WebElement element = driver.findElement(By.
	xpath("//a[text()='Forgotten Password?']"));

   Actions a=new Actions(driver);
   a.contextClick(element).perform();
   
  Robot r = new Robot();
 r.keyPress(KeyEvent.VK_W);
 r.keyRelease(KeyEvent.VK_W);
 
	}

}
