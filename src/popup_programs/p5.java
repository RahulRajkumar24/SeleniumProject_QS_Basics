package popup_programs;    //20/12/2021 javascript popup porgram
import java.util.concurrent.TimeUnit;
import java.util.function.Function;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.google.auto.common.Visibility;

public class p5{

	

	public static void main(String[] args) throws InterruptedException  {
		 System.setProperty("webdriver.chrome.driver","./drivers/chromedriver.exe");
		   WebDriver driver = new ChromeDriver();
		  
		   	driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS);
		   
		   driver.get("https://www.flipkart.com");
		   

	       driver.findElement(By.xpath("//button[@class='_2KpZ61 _2doB4z' ]")).click();
	       

	     
	
	}
}


