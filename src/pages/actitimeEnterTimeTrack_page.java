package pages; //28/12/2021

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class actitimeEnterTimeTrack_page {
	@FindBy(xpath="//a[@class='content users']")
	public WebElement users;
	
	@FindBy(id="logoutLink")
	public WebElement logout;
	
	public actitimeEnterTimeTrack_page(WebDriver driver) {
		
		PageFactory.initElements(driver, this);
	}

	
}

