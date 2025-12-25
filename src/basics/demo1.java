package basics;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class demo1 {
	
	static {
		System.setProperty("webdriver.chrome.driver","./drivers/chromedriver.exe"); //sets the path for executable
		// can do inside static block also because static block is in class
	}
	public static void main(String[] args) {
		
	WebDriver driver = new ChromeDriver(); // launch the chrome browser
			
			driver.get("https://www.amazon.com"); // fetches the web app
			
			driver.close(); //closes the web app
	}

}

