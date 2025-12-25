package basics;


import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class p13 {
  
   public static void main(String[] args) {
   System.setProperty("webdriver.chrome.driver","./drivers/chromedriver.exe");
   WebDriver driver = new ChromeDriver();
   
   driver.get("file:///G:/Selenium%20web%20programs/sel1.html"); //idetifies web element using id
   
  //WebElement link=driver.findElement(By.id("i1")); 
   //identifies the webelement using
   //WebElement link=driver.findElement(By.id("n1"));
   //WebElement link=driver.findElement(By.id("c1"));
  // WebElement link=driver.findElement(By.tagName("a"));
   //WebElement link=driver.findElement(By.linkText("Facebook"));
   WebElement link=driver.findElement(By.partialLinkText("Face"));
   link.click(); //click the web element
   
}
}
  

