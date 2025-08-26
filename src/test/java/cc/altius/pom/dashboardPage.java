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
public class dashboardPage {
	WebDriver driver;
	Readconfig rc = new Readconfig();
	@FindBy(xpath ="//span[contains(text(),'Full Master Data Sync')]")private WebElement fullmasterDataSync;
	@FindBy(xpath="//a[@class='nav-link titleColorModule1 active']/b[2]")private WebElement pageTitle;
	@FindBy(partialLinkText="Tree Forecast")private WebElement treeForecast;
	@FindBy(partialLinkText="Manage Tree")private WebElement manageTree;
	@FindBy(xpath="//i[@title='Logout']")private WebElement Logout;
	@FindBy(xpath="//div[@class='react-confirm-alert-button-group']/button[contains(text(),'Yes')]")private WebElement logoutYes;
	
		public dashboardPage(WebDriver driver)
		{
			this.driver = driver;
			PageFactory.initElements(driver, this);
		}
		
		
		public void waitFordashBoard ()
		{
			Utility.fluentVisibility(120, fullmasterDataSync);
			System.out.println("sync complete");
		}
		
		public void clickTreeForecast()
		{
			Utility.fluentClickable(10, treeForecast);
			System.out.println("Fluent wait complte for tree forcast");
			treeForecast.click();
		}
		public void clickmanageTree()
		{
			Utility.fluentClickable(10, manageTree);
			System.out.println("Fluent wait complte for manageTree ");
			manageTree.click();
		}
		public boolean verifyDashboardPage() {
			String page = "Dashboard";
			String currentUrl = driver.getCurrentUrl();
			if (currentUrl.contains(rc.getDashboardPageUrl())) {
				if (pageTitle.getText().equals(page)) {
					Utility.ExtentLogPass(page + " page verified");
				} else {
					Utility.ExtentLogWarn(page + " page title do not match.");
					Utility.ExtentLogInfo("Expected title -" + page + "    actual title -" + pageTitle.getText());
				}
				return true;
			} else {
				Utility.ExtentLogFail(page + " Page url not verified");
				Utility.ExtentLogInfo("actual title -" + currentUrl + "    Expected title -" + rc.getDashboardPageUrl());
				return false;
			}
		}
		public void logout()
		{
			Logout.click();
			Utility.fluentVisibility(10, logoutYes);
			logoutYes.click();
			
		}

}
