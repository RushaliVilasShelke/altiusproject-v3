package cc.altius.test;

import org.testng.Assert;
import org.testng.annotations.Test;

import cc.altius.base.BaseClass;
import cc.altius.base.dataProvider;
import cc.altius.pom.LoginPage;
import cc.altius.pom.ManageTreePage;
import cc.altius.pom.dashboardPage;
import test.UserDetails;

/**
 * @author ${Kartik Gavhale}
 *
 *         ${Automation}
 */
public class logintest extends BaseClass {
	LoginPage lp;
	dashboardPage dp;
	ManageTreePage mtp;
//
//	@Test(dataProvider ="loginData" ,dataProviderClass= dataProvider.class, enabled=false )
//	public void login(String username , String password ,String condition) {
//		lp = new LoginPage(driver);
////	    int i = tc.getAllTestMethods()[0].getCurrentInvocationCount()+1;
//	    lp.setUser(username);
//	    lp.setPassword(password);
//	    lp.SubmitLogin();
//	    if(condition.equals("Yes")) {
//	    dp = new dashboardPage(driver);
//	    dp.waitFordashBoard();
//	    Assert.assertTrue(dp.verifyDashboardPage());
//	    dp.logout();
//	    lp = new LoginPage(driver);
//	    lp.verifyLoginPage();
//	    }else {
//	    	 lp.verifyLoginFailed();
//	    }
	    
	    
	    
		
//	}
	@Test(dataProvider ="loginjson" ,dataProviderClass= dataProvider.class )
	public void login(UserDetails input) {
		lp = new LoginPage(driver);
//	    int i = tc.getAllTestMethods()[0].getCurrentInvocationCount()+1;
		System.out.println(input.getUsername());
	    lp.setUser(input.getUsername());
	    lp.setPassword(input.getPassword());
	    lp.SubmitLogin();
	    if(input.getCondition().equals("Yes")) {
	    dp = new dashboardPage(driver);
	    dp.waitFordashBoard();
	    Assert.assertTrue(dp.verifyDashboardPage());
	    dp.logout();
	    lp = new LoginPage(driver);
	    lp.verifyLoginPage();
	    }else {
	    	 lp.verifyLoginFailed();
	    }
	    
	    
	    
		
	}

}
