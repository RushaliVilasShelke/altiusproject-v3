package cc.altius.test;

import org.testng.annotations.Test;

import cc.altius.base.dataProvider;
import test.UserDetails;
import cc.altius.utility.*;

/**
 * @author ${Kartik Gavhale}
 *
 * ${Automation}
 */


public class demoTest 
{
	//@Test(dataProvideUtility.fluentVisibility(20, username);
	@Test(dataProvider ="loginjson" ,dataProviderClass= dataProvider.class)
	
	public void t(UserDetails input)
	{
		System.out.println("======"+input.getUsername()+"=========");
		System.out.println("======"+input.getPassword()+"=========");
		System.out.println("======"+input.getCondition()+"=========");
		}

}
