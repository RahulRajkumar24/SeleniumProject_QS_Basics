package basics;  //  3/12/2021 web page login with css selectors using 

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class facebooklogin3 {

	public static void main(String[] args)
	{
		 System.setProperty("webdriver.chrome.driver","./drivers/chromedriver.exe");
		   WebDriver driver = new ChromeDriver();
		   driver.get("https://www.facebook.com"); //fetches from facebook
		   driver.findElement(By.xpath("//input[@id='email']")).sendKeys("abcde"); //type html there and ctrl+f=//input[@id='email' press this
		   driver.findElement(By.xpath("//input[@name='pass']")).sendKeys("12345");//type html there and ctrl+f=//input[@name='pass' press this
		   driver.findElement(By.xpath(" //button[@name='login']")).click(); //type html there and ctrl+f= //button[@name='login'] press this
		   
	}
	
	
}

