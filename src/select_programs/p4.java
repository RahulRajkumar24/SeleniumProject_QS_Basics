package select_programs; //30/12/2021

import java.awt.AWTException;
import java.util.List;
import java.util.TreeSet;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class p4 {
	
	public static void main(String[] args) throws AWTException, InterruptedException {
		   System.setProperty("webdriver.chrome.driver", "./drivers/chromedriver.exe");
				
		   WebDriver driver = new ChromeDriver();
		   driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		   driver.get("https://www.facebook.com");
		   driver.findElement(By.xpath("//a[text()='Create New Account']")).click();
	//handles the day
		   WebElement  day=driver.findElement(By.id("day"));
		 Select s1=new Select(day);
		 s1.selectByValue("1");
	//select the month	 
		WebElement month=driver.findElement(By.id("month"));
		Select s2=new Select(month);
		s2.selectByValue("8");
		
		
		
		
	}
}
		 