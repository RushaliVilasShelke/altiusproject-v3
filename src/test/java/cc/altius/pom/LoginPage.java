package cc.altius.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import cc.altius.base.Readconfig;
import cc.altius.utility.Utility;

/**
 * @author ${Kartik Gavhale}
 *
 * ${Automation}
 */
public class LoginPage 
{	
	WebDriver driver;
	Readconfig rc = new Readconfig();
	@FindBy(xpath="//input[@id='emailId']")private WebElement username;
	@FindBy(xpath="//input[@id='password']")private WebElement password;
	@FindBy(xpath = "//button[@class='px-4 btn btn-primary']")private
	WebElement submit;
	@FindBy(xpath="//h5[@id='div2']")private WebElement incorrectCredMessage;
	
	
	
	public LoginPage(WebDriver driver)	
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	//etUsername
	
	public void setUser(String value)
	{
		Utility.fluentVisibility(10,username);
		username.clear();
		username.sendKeys(value);
	}
	
	public void setPassword(String value)
	{
		password.clear();
		password.sendKeys(value);
	}
	public void SubmitLogin() {

		System.out.println("im in submit button step");
		submit.click();
	}


	public void login()
	{
		Utility.fluentVisibility(20, username);
		System.out.println("fluent wait complete");
		setUser("shubham.y@altius.cc");
		
		setPassword("Pass@1234");
		
		SubmitLogin();
	}
	
	public void verifyLoginFailed()
	{
//		boolean con =incorrectCredMessage.isDisplayed();
//		if(con)
//		{
//			Utility.ExtentLogInfo("login failed message displayed");
//		}else {
//			Utility.ExtentLogWarn("login failed message not displayed");
//		}
//		return con;
		
		Utility.fluentVisibility(30, incorrectCredMessage);
	}
	
	public boolean verifyLoginPage() {
		String page = "Dashboard";
		String currentUrl = driver.getCurrentUrl();
		if (currentUrl.contains(rc.getLoginPageUrl())) {
			Utility.ExtentLogPass(page + " page verified");
			return true;
		} else {
			Utility.ExtentLogFail(page + " Page url not verified");
			Utility.ExtentLogInfo("actual title -" + currentUrl + "    Expected title -" + rc.getLoginPageUrl());
			return false;
		}
	}
		public boolean verifylogout() {
		String page = "Login";
		String currentUrl = driver.getCurrentUrl();
		if (currentUrl.contains("https://uat.quantificationanalytics.org/#/logout/static.logoutSuccess")) {
			Utility.ExtentLogPass(page + " page verified");
			return true;
		} else {
			Utility.ExtentLogFail(page + " Page url not verified");
			Utility.ExtentLogInfo("actual title -" + currentUrl + "    Expected title -" + "https://uat.quantificationanalytics.org/#/logout/static.logoutSuccess");
			return false;
		}
	}
}
