package javascript_programs; //windows.scrollBy(x,y) method 14/12/2021

import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.v85.domsnapshot.model.TextBoxSnapshot;


public class p2{
	
	
		 
	public static void main(String[] args) throws InterruptedException  {
	System.setProperty("webdriver.chrome.driver","./drivers/chromedriver.exe");
		
	WebDriver driver = new ChromeDriver(); // launch the chrome browser
			
	driver.get("https:www.actiTime.com");// fetches the web app
	Thread.sleep(3000);
	WebElement element=driver.findElement(By.xpath("(//a[text()='Start Free Trial'])[3]"));
	
	int x=element.getLocation().getX();
	int y=element.getLocation().getY();
	
	
	JavascriptExecutor j=(JavascriptExecutor) driver;
	j.executeScript("window.scrollBy("+x+","+y+")");
	}
}
	
	
	



