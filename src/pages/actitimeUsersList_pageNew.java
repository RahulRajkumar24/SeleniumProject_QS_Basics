package pages;  //29/12/2021

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class actitimeUsersList_pageNew {

	@FindBy(xpath="//div[text()='New User']")
	private WebElement newUser;
	
	public void clickNewUser()
	{
		this.newUser.click();
	}
	
	
	public actitimeUsersList_pageNew(WebDriver driver) {
		
		PageFactory.initElements(driver, this);
	}
}
