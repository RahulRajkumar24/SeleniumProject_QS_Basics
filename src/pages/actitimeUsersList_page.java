package pages;  //28/12/2021

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class actitimeUsersList_page {

	@FindBy(xpath="//div[text()='New User']")
	public WebElement newUser;
	
	
	public actitimeUsersList_page(WebDriver driver) {
		
		PageFactory.initElements(driver, this);
	}
}
