package select_programs; //30/12/2021

import java.awt.AWTException;
import java.util.List;
import java.util.TreeSet;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class p3 {
	
	public static void main(String[] args) throws AWTException, InterruptedException {
		   System.setProperty("webdriver.chrome.driver", "./drivers/chromedriver.exe");
				
		   WebDriver driver = new ChromeDriver();
		 
				
		   driver.get("file:///G:/Selenium%20web%20programs/kafebiriyani.html");
		    WebElement listBox = driver.findElement(By.id("kafeBiriyani"));
		 
		    Select s=new Select(listBox);
		
		    List<WebElement> allopt = s.getOptions();
		    TreeSet<String> t=new TreeSet<>();
		 for(WebElement lv:allopt)
		 {
			 t.add(lv.getText());
		 }
		 System.out.println(t);
}
}