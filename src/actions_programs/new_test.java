package actions_programs;

import java.awt.AWTException;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class new_test {
	public static void main(String[] args) throws AWTException {
		   System.setProperty("webdriver.chrome.driver", "./drivers/chromedriver.exe");
				
		   WebDriver driver = new ChromeDriver();
				
		   driver.manage().timeouts().		implicitlyWait(10, TimeUnit.SECONDS);

		  driver.get("https://trello.com/login");
		  
		  driver.findElement(By.name("user")).sendKeys("rahulrajkumarb24@gmail.com");
		  driver.findElement(By.id("user")).click(); //login
		 
		  driver.findElement(By.name("password")).sendKeys("Saibaba@24");
		  driver.findElement(By.id("login-submit")).click();//password
		 
		  driver.findElement(By.xpath("//p[@class='szBTSFrvPTLGHM']")).click();// click create
		  driver.findElement(By.xpath("//p[@class='szBTSFrvPTLGHM']")).click();
		//  driver.findElement(By.xpath("")).click();
		  //driver.findElement(By.xpath()).click();
		 
		  driver.findElement(By.xpath("//span[@title='Rahul B (rahulrajkumarb24)']")).click(); //logout
		  driver.findElement(By.xpath("//p[@class='szBTSFrvPTLGHM']")).click();
		  
		  
		  
		  
}

	
}
