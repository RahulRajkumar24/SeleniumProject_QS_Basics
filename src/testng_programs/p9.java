package testng_programs; //06/01/2022

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import graphql.com.google.common.collect.ObjectArrays;

public class p9 {
	@DataProvider
	public Object[][] getdata()
	{
		Object[][] data=new ObjectArrays[3][2];
		data[0][0]="admin";
		data[0][1]="manager";
		data[1][0]="trainee";
		data[1][1]="trainee";
		data[2][0]="rahul";
		data[2][1]="2406";
		return data;
		
	}
	
	@Test(dataProvider="getdata")
	public void loginscript(String un,String pw)
	{
		
		System.setProperty("webdriver.chrome.driver","./drivers/chromedriver.exe");
		   WebDriver driver = new ChromeDriver();
		    
		   driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS);
		   
		   System.setProperty("webdriver.chrome.driver","./drivers/chromedriver.exe");
		   
		   driver.get("https://demo.actitime.com/login.do");
		   
		   driver.findElement(By.name("username")).sendKeys(un); 
		   driver.findElement(By.name("pwd")).sendKeys(pw);
		   driver.findElement(By.id("loginButton")).click();
		   driver.close();
		
}
}
