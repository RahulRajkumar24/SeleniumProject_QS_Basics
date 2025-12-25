package basics; //program to open in flipkart where shoes price greater than 2k 10/12/2021

import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class flipkart1 {
	
	
		 
	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver","./drivers/chromedriver.exe");
		
	WebDriver driver = new ChromeDriver(); // launch the chrome browser
			
			driver.get("https://www.flipkart.com");// fetches the web app
			driver.findElement(By.xpath("//button[@class='_2KpZ6l _2doB4z']")).click(); //for closing xpath
			driver.findElement(By.xpath("//input[@name='q']")).sendKeys("woodlands shoes"); //in searchbar xpath
			driver.findElement(By.xpath("//button[@class='L0Z3Pu']")).click(); //for bhootagannadi x path
			Thread.sleep(4000);
			List<WebElement> titles = driver.findElements(By.xpath("//a[@class='IRpwTa']")); //for casual mens shoes text xpath
			
			
		//	for(WebElement lv:titles)
		//	{ 
		//		System.out.println(lv.getText());
         //	}
			List<WebElement> prices =driver.findElements(By.xpath("//a[@class='IRpwTa']/..//div[@class='_30jeq3']"));
	
		//	for(WebElement lv:prices)
		//	{ 
		//	System.out.println(lv.getText());
		//	}		
			
	
	for(int i=0;i<titles.size(); i++)  //modifies using for loop 10/12/2021
	{
		 String pr=prices.get(i).getText(); // using some string method 10/12/2021
		  int pr2=Integer.parseInt(pr.substring(1).replace(",", ""));  //using parseint method 10/12/2021
		
		if(pr2>=2000) 
		System.out.println(titles.get(i).getText()+ "=" + prices.get(i).getText());
	}
}
}