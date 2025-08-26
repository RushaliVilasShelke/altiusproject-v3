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
public class ManageTreePage
{
		WebDriver driver;
		Readconfig rc = new Readconfig();
		@FindBy(xpath="//a[@class='nav-link titleColorModule2 active']/b[2]")private WebElement pageTitle;
		@FindBy(xpath ="//span[contains(text(),'Full Master Data Sync')]")private WebElement fullmasterDataSync;
		
			public ManageTreePage(WebDriver driver)
			{
				this.driver = driver;
				PageFactory.initElements(driver, this);
			}
			
			public void waitmanagetress ()
			{
				Utility.fluentVisibility(120, fullmasterDataSync);
				System.out.println("sync complete");
			}
			public boolean verifyManageTreePage() {
				String page = "Manage Tree";
				String currentUrl = driver.getCurrentUrl();
				if (currentUrl.contains(rc.getManageTreePageUrl())) {
					if (pageTitle.getText().equals(page)) {
						Utility.ExtentLogPass(page + " page verified");
					} else {
						Utility.ExtentLogWarn(page + " page title do not match.");
						Utility.ExtentLogInfo("Expected title -" + page + "    actual title -" + pageTitle.getText());
					}
					return true;
				} else {
					Utility.ExtentLogFail(page + " Page url not verified");
					Utility.ExtentLogInfo("actual title -" + currentUrl + "    Expected title -" + rc.getManageTreePageUrl());
					return false;
				}
			}
			
}
