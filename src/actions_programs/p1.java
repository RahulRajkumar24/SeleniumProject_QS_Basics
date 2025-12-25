package actions_programs;  //25/12/2021 

import java.awt.AWTException;
import java.awt.Robot;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class p1 {

	public static void main(String[] args) throws AWTException {
   System.setProperty("webdriver.chrome.driver", "./drivers/chromedriver.exe");
		
   WebDriver driver = new ChromeDriver();
		
   driver.manage().timeouts().		implicitlyWait(10, TimeUnit.SECONDS);

  driver.get("https://www.vtiger.com/home/");

 WebElement element = driver.findElement(By.
	xpath("//a[contains(text(),'Resources')]"));
 
 Actions a=new Actions(driver);
 a.moveToElement(element).perform();
// int x = element.getLocation().getX();
// int y = element.getLocation().getY();
// 
// Robot r=new Robot();
// r.mouseMove(x, y);
 
	}

}
