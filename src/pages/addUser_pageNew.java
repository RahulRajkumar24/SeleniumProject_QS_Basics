package pages;  //28/12/2021

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class addUser_pageNew {

	@FindBy(xpath="(//input[@name='firstName'])[2]")
	private WebElement firstName;
	
	@FindBy(xpath="(//input[@name='lastName'])[2]")
	private WebElement lastName;
	
	@FindBy(xpath="(//input[@name='email'])[2]")
	private WebElement email;
	
	@FindBy(xpath="(//div[text()='Save & Send Invitation']")
	public WebElement save;
	
	 public void createUser(String fn,String ln,String email)
	 {
		 this.firstName.sendKeys(fn);
		 this.lastName.sendKeys(ln);
		 this.email.sendKeys(email);
		 this.save.click();
	 }
	
	public addUser_pageNew(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
}
