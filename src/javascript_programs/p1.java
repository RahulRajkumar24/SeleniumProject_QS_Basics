package javascript_programs; //getcss and checkbox method 13/12/2021

import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.v85.domsnapshot.model.TextBoxSnapshot;


public class p1{
	
	
		 
	public static void main(String[] args) throws InterruptedException  {
	System.setProperty("webdriver.chrome.driver","./drivers/chromedriver.exe");
		
	WebDriver driver = new ChromeDriver(); // launch the chrome browser
			
	driver.get("file:///C:/Users/Vinaya/Desktop/webelementex2.html");// fetches the web app
	WebElement textBox=driver.findElement(By.id("i1"));
	
	
	System.out.println(textBox.isEnabled());
	
	JavascriptExecutor j=(JavascriptExecutor) driver;
	j.executeScript("document.getElementById('i1').value='rajkumar'");
	}
	
	
	}



