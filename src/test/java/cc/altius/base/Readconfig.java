package cc.altius.base;

import java.io.File;
import java.io.FileInputStream;
import java.util.Properties;

import cc.altius.utility.Utility;

/**
 * @author ${Kartik Gavhale}
 *
 *         ${Automation}
 */


/*
 * 1. Copy paste the methods and change method name and property name
 * 
 */


public class Readconfig {
	 Properties pro;

	public Readconfig()  {
		try {
		File file= new File("./Resource/config.properties");
		FileInputStream fi = new FileInputStream(file);
			pro = new Properties();
			pro.load(fi);//key value load 
		}catch(Exception e)
		{
			Utility.ExtentLogInfo("Read config fail");
		}
	}
	public  String getProjectName()
	{
		return pro.getProperty("ProjectName");
		
	}
	public  String getQAName()
	{
		return pro.getProperty("QAName");
		
	}
	public  String getBaseUrl()
	{
		return pro.getProperty("BaseURL");
		
	}
	public  String getDashboardPageUrl()
	{
		return pro.getProperty("DashboardPageURL");
		
	}
	public  String getManageTreePageUrl()
	{
		return pro.getProperty("ManageTreePageURL");
		
	}
	public  String getLoginPageUrl()
	{
		return pro.getProperty("LoginPageURL");
		
	}

}
