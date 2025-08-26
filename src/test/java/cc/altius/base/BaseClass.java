
/**
 * @author ${Kartik Gavhale}
 *
 * ${Automation}
 */

/*
 * 1. Do not change the content in the class
 * 2. BaseUrl to be set in config file in resourced and return method to be created for others in ReadConfig.class
 * 
 */
package cc.altius.base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;

import cc.altius.utility.ExtentReport;
import cc.altius.utility.Utility;

public class BaseClass {
	public static WebDriver driver;
Readconfig rc = new Readconfig();
	@BeforeSuite
	public void beforeSuite() {
		ExtentReport.setExtent();
	}

	@AfterSuite
	public void afterSuite() {
		ExtentReport.endReport();
	}

	@BeforeClass
	public void setUp() {
		ChromeOptions co = new ChromeOptions();
		co.addArguments("--remote-allow-origins=*");
		driver = new ChromeDriver(co);
		driver.manage().window().maximize();
		driver.get(rc.getBaseUrl());
	}

	@AfterClass
	public void tearDown() throws InterruptedException {
		Utility.implicit(3);
		driver.quit();
	}

}
