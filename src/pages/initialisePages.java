package pages;  //29/12/2021

import org.openqa.selenium.WebDriver;

public class initialisePages {

	public actitimeLogin_pageNew actitimeLogin;
	public actitimeEnterTimeTrack_pageNew actitimeEnter;
	public actitimeUsersList_pageNew Userlist;
	public addUser_pageNew addUser;
	
	public initialisePages(WebDriver driver)
	{
	this.actitimeLogin=new actitimeLogin_pageNew(driver);
	this.actitimeEnter=new actitimeEnterTimeTrack_pageNew(driver);
	this.Userlist=new actitimeUsersList_pageNew(driver);
	this.addUser=new addUser_pageNew(driver);
	
	
	
	}
}
