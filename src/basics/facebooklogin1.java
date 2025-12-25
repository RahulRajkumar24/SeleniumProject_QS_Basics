package basics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class facebooklogin1 {

	public static void main(String[] args) {
		 System.setProperty("webdriver.chrome.driver","./drivers/chromedriver.exe");
		   WebDriver driver = new ChromeDriver();
		   driver.get("https://www.facebook.com");
		   driver.findElement(By.cssSelector("input[id='email']")).sendKeys("abcde"); //type html there and ctrl+f="input[tabindex='1'] press this
		   driver.findElement(By.cssSelector("input[id='pass']")).sendKeys("12345");
		   driver.findElement(By.cssSelector("input[name='login']")).click(); //type html there and ctrl+f="input[tabindex='1'] press this
		   
}
}