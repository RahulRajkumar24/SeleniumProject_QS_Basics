package testng_programs;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

public class p8 extends Basetest2 {
	@Test
	public void fbLoginscript()
	{
		driver.get("https://www.facebook.com");
		   driver.findElement(By.cssSelector("input[id='email']")).sendKeys("abcde"); //type html there and ctrl+f="input[tabindex='1'] press this
		   driver.findElement(By.cssSelector("input[id='pass']")).sendKeys("12345");
		   driver.findElement(By.cssSelector("input[name='login']")).click(); 	

	}


}
