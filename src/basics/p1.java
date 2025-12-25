package basics;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class p1 {
	
	static {
		System.setProperty("webdriver.chrome.driver","./drivers/chromedriver.exe"); //sets the path for executable
		// can do inside static block also because static block is in class
	}
	public static void main(String[] args) {
		
	WebDriver driver = new ChromeDriver(); // launch the chrome browser
			
			driver.get("https://www.amazon.com"); // fetches the web app
			String title = driver.getTitle(); // to fetch title of web page
			System.out.println(title);
			String url = driver.getCurrentUrl(); // to fetch current url
			System.out.println(url);
			String ps=driver.getPageSource(); // return the source of code
			 
			driver.close(); //closes the web app
	}

}

