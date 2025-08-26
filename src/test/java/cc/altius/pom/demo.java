package cc.altius.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

import cc.altius.base.Readconfig;
/*----------------Info----------------
 * 1. Use the same format to make Page.class 
 * 2. Refactor name of class according to use and same name to be set in object of class
 * 3. Name of method should be self explanatory and non-static
 */
/**
 * @author ${Kartik Gavhale}
 *
 * ${Automation}
 */
public class demo {
	
	WebDriver driver;
	Readconfig rc = new Readconfig();
	
	
	
	public demo(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}

	
	public void demo1()
	{
		System.out.println("in demo class");
	}
}
