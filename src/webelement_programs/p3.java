package webelement_programs; //get tagname method 13/12/2021

import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class p3{
	
	
		 
	public static void main(String[] args) throws InterruptedException  {
	System.setProperty("webdriver.chrome.driver","./drivers/chromedriver.exe");
		
	WebDriver driver = new ChromeDriver(); // launch the chrome browser
			
	driver.get("https://www.actiTime.com/login.do");// fetches the web app
	WebElement link=driver.findElement(By.xpath("//a[text()='actiTime Inc.']"));
	
	System.out.println(link.isDisplayed());
	String tn=link.getTagName();
	
	if(tn.equals("a"))
		System.out.println("its a link");
	else
		System.out.println("its not a link");
	
	driver.quit();
	}
}
