package pages;  //29/12/2021 

import java.awt.AWTException;
import java.awt.Robot;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class actitimeLogin_pageNew {

@FindBy(name="username")private WebElement username;

@FindBy(name="pwd")private WebElement password;

@FindBy(name="loginButton")private WebElement loginButton;

public actitimeLogin_pageNew(WebDriver driver) {
	// TODO Auto-generated constructor stub
}

public void setUserName(String un)
{
	 this.username.sendKeys(un);
}

public void setPassword(String pw)
{
	 this.username.sendKeys(pw);
}
public void clickLogin()
{
	 this.loginButton.click();
}

public void login(String un,String pw)
{
	
	this.username.sendKeys(un);
	this.password.sendKeys(pw);
    this.loginButton.click();
}

public void actitimeLogin_page(WebDriver driver) {
	PageFactory.initElements(driver, this);
}

}
