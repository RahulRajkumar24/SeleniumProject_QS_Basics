package basics;  //  3/12/2021 web page login with css selectors using 

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class p17 {

	public static void main(String[] args) {
		 System.setProperty("webdriver.chrome.driver","./drivers/chromedriver.exe");
		   WebDriver driver = new ChromeDriver();
		   driver.get("https://www.facebook.com"); //fetches from web page sel3.html
		   driver.findElement(By.cssSelector("input#email")).sendKeys("abcde"); //type html there and ctrl+f="input[tabindex='1'] press this
		   driver.findElement(By.cssSelector("input#pass")).sendKeys("12345");
		   driver.findElement(By.cssSelector("button[name='login']")).click(); //type html there and ctrl+f="input[tabindex='1'] press this
		   
	}
	
	
}
