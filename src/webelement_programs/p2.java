package webelement_programs; //to handle multiple tabs 11/12/2021

import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class p2{
	
	
		 
	public static void main(String[] args) throws InterruptedException  {
	System.setProperty("webdriver.chrome.driver","./drivers/chromedriver.exe");
		
	WebDriver driver = new ChromeDriver(); // launch the chrome browser
			
	driver.get("https://www.actiTime.com/login.do");// fetches the web app

	String mainHandle = driver.getWindowHandle();
    driver.findElement(By.xpath(("//a[text()='actiTime Inc.']")));
	
	Thread.sleep(5000);
	Set<String> allHandles = driver.getWindowHandles();
     for(String lv: allHandles)
{
	driver.switchTo().window(lv);
	if(lv.equals(mainHandle))
		driver.close();
	}	 
     
     WebElement element=driver.findElement(By.xpath("(//a[text()='Start Free Trial'][3]"));
     int x=element.getLocation().getX();
     int y=element.getLocation().getX();
	 System.out.println(x);
	 System.out.println(y);
	
	}
	
}

