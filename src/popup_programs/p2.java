package popup_programs;    //18/12/2021 popup progams also continued on 20/12/2021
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

public class p2{

	

	public static void main(String[] args) throws InterruptedException  {
		 System.setProperty("webdriver.chrome.driver","./drivers/chromedriver.exe");
		   WebDriver driver = new ChromeDriver();
		  
		   	driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS);
		   
		   driver.get("https://demo.actitime.com/login.do");
		   
		   driver.findElement(By.name("username")).sendKeys("admin");
		   driver.findElement(By.name("pwd")).sendKeys("manager");
		   driver.findElement(By.id("loginButton")).sendKeys(Keys.ENTER);
	   
	       driver.findElement(By.xpath("//a[@class='content users']")).click();

	       driver.findElement(By.xpath("//div[text()='New User']")).click();
	       
	       Thread.sleep(4000);
	       driver.findElement(By.xpath("//input[@names='firstName'])[2]")).sendKeys("rahul");
	       driver.findElement(By.xpath("//div[@class='closeButton hideButton_panelContainer']")).click();

	       WebDriverWait wait = new WebDriverWait(driver, 10); 
	       wait.until(ExpectedConditions.alertIsPresent());
	       Alert a = driver.switchTo().alert(); // clicks on ok button
         //   a.accept();  
	    String  text=a.getText();
	    System.out.println(text); // clicks on cancel button
	    a.dismiss();
	
	}
}



