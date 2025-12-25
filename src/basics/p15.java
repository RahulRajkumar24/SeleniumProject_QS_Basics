package basics;  //  2/12/2021 web page login with css selectors

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class p15 {

	public static void main(String[] args) {
		 System.setProperty("webdriver.chrome.driver","./drivers/chromedriver.exe");
		   WebDriver driver = new ChromeDriver();
		   driver.get("G:/Selenium%20web%20programs/sel3.html"); //fetches from web page sel3.html
		   driver.findElement(By.cssSelector("input[tabindex='1']")).sendKeys("java"); //type html there and ctrl+f="input[tabindex='1'] press this
		   driver.findElement(By.cssSelector("input[tabindex='2']")).sendKeys("selenium");
	}
	
}