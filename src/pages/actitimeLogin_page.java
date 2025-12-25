package pages;  //27/12/2021 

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

public class actitimeLogin_page {

@FindBy(name="username")public WebElement username;

@FindBy(name="pwd")public WebElement password;

@FindBy(name="loginButton")public WebElement loginButton;

public void actitimeLogin_page(WebDriver driver) {
	PageFactory.initElements(driver, this);
}

}
