package basics;


import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class p14 {
  
   public static void main(String[] args) 
   {
   System.setProperty("webdriver.chrome.driver","./drivers/chromedriver.exe");
   WebDriver driver = new ChromeDriver();
   
   driver.get("file:///G:/Selenium%20web%20programs/sel2.html");//idetifies web element using id
   WebElement textbox = driver.findElement(By.id("i1"));
   textbox.sendKeys("Rajkumar");
   }
}
   