package webelement_programs; //get tagname method 13/12/2021

import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class p4{
	
	
		 
	public static void main(String[] args) throws InterruptedException  {
	System.setProperty("webdriver.chrome.driver","./drivers/chromedriver.exe");
		
	WebDriver driver = new ChromeDriver(); // launch the chrome browser
			
	driver.get("https://demo.actiTime.com/login.do");// fetches the web app
	WebElement element=driver.findElement(By.id("Please identify yourself"));
	String att1=element.getAttribute("id");
	String att2=element.getAttribute("class");
	System.out.println(att1);
	System.out.println(att2);
	
 	String cssatt1=element.getCssValue("font-family");
	String cssatt2=element.getCssValue("font-size");
	
	System.out.println(cssatt1);
	System.out.println(cssatt2);
	driver.quit();
	}
}
