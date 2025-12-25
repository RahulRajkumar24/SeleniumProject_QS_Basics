package webelement_programs; //getcss and checkbox method 13/12/2021

import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class p5{
	
	
		 
	public static void main(String[] args) throws InterruptedException  {
	System.setProperty("webdriver.chrome.driver","./drivers/chromedriver.exe");
		
	WebDriver driver = new ChromeDriver(); // launch the chrome browser
			
	driver.get("https://demo.actiTime.com/login.do");// fetches the web app
	WebElement un=driver.findElement(By.name("username"));
	un.sendKeys("admin");
	Thread.sleep(3000);
	
	un.clear();
	
	WebElement checkbox=driver.findElement(By.id("keepLoggedInCheckBox"));
	System.out.println(checkbox.isSelected());
	checkbox.click();
	System.out.println(checkbox.isSelected());
	
	
	
	
	}
}
