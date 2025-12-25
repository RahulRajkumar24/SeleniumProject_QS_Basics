package popup_programs; 

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.io.IOException;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;



public class p8 {
	
	
		 
	public static void main(String[] args) throws InterruptedException, IOException, AWTException {
		System.setProperty("webdriver.gecko.driver","./drivers/geckodriver.exe");
		
		FirefoxDriver driver = new FirefoxDriver();
	
	driver.get("https://www.selenium.dev/downloads");
	
	driver.findElement(By.xpath("(//p[text()='Java']/..//a[@class='card-link'])[1]")).click();
	
	Robot r= new Robot();
	r.keyPress(KeyEvent.VK_ALT);
	r.keyPress(KeyEvent.VK_S);
	
	r.keyRelease(KeyEvent.VK_ALT);
	r.keyRelease(KeyEvent.VK_S);
	
	r.keyPress(KeyEvent.VK_ENTER);
	r.keyRelease(KeyEvent.VK_ENTER);
	
	
	}
	
}
