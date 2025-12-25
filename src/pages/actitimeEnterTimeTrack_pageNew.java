package pages; //29/12/2021

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class actitimeEnterTimeTrack_pageNew {
	@FindBy(xpath="//a[@class='content users']")
	private WebElement users;
	
	@FindBy(id="logoutLink")
	private WebElement logout;
	
	@FindBy(xpath="//a[@class='content reports']")
	private WebElement reports;
	
	public void clickUser()
	{
		this.users.click();
	}
	
	
	public actitimeEnterTimeTrack_pageNew(WebDriver driver) {
		
		PageFactory.initElements(driver, this);
	}

	
}

