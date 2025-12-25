package pages;  //28/12/2021

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class addUser_page {

	@FindBy(xpath="(//input[@name='firstName'])[2]")
	public WebElement firstName;
	
	@FindBy(xpath="(//input[@name='lastName'])[2]")
	public WebElement lastName;
	
	@FindBy(xpath="(//input[@name='email'])[2]")
	public WebElement email;
	
	@FindBy(xpath="(//div[text()='Save & Send Invitation']")
	public WebElement save;
	
	
	
	public addUser_page(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
}
