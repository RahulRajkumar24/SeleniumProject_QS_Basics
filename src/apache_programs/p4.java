package apache_programs; //24/12/2021

import java.io.FileInputStream;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class p4 {

	System.setProperty("webdriver.chrome.driver","./drivers/chromedriver.exe");
	   WebDriver driver = new ChromeDriver();
	    
	   
	   driver.get("https://demo.actitime.com/login.do");
	   
	   driver.findElement(By.id("username")).sendKeys("admin");
	   
	   driver.findElement(By.id("pwd")).sendKeys("manager");
	   
	   driver.findElement(By.id("login")).click();

	   try
	   {
		   FileInputStream f= new FileInputStream("./data/excel.xlsx");
		   workbook book= WorkbookFactory.create(f);
		
		   String d= book.get
	   }
}
