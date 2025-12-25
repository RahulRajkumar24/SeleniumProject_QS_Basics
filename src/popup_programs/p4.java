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

public class p4{

	

	public static void main(String[] args) throws InterruptedException  {
		 System.setProperty("webdriver.chrome.driver","./drivers/chromedriver.exe");
		   WebDriver driver = new ChromeDriver();
		  
		   	driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS);
		   
		   driver.get("file:///C:/Users/Vinaya/Desktop/prompt.html");
		   

	       driver.findElement(By.xpath("//button[text()='Try it']")).click();
	       

	       WebDriverWait wait = new WebDriverWait(driver, 10); 
	       wait.until(ExpectedConditions.alertIsPresent());
	       Alert a = driver.switchTo().alert(); // clicks on ok button
            a.sendKeys("Deepa Sannidhi");
            a.accept();
	    
	
	}
}

