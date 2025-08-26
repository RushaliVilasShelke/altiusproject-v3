
/**
 * @author ${Kartik Gavhale}
 *
 * ${Automation}
 */package cc.altius.utility;



import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.Status;

public class Listners  extends ExtentReport implements ITestListener
{

	@Override
	public void onTestStart(ITestResult result) 
	{
		test=extent.createTest("Test -"+result.getInstance().getClass().getSimpleName()+"--"+result.getName()); 
	
		log.info("==============Test -"+result.getInstance().getClass().getSimpleName()+"--"+ result.getName() +" Started=============");
	}

	@Override
	public void onTestSuccess(ITestResult result) 
	{
		
		if (result.getStatus() == ITestResult.SUCCESS)
		{
			   test.log(Status.PASS, "Pass Test case is: " +result.getInstance().getClass().getSimpleName()+"--"+ result.getName());
		}
		log.info("==============Test "+result.getInstance().getClass().getSimpleName()+"--"+ result.getName() +" Finished=============");
		
	}

	@Override
	public void onTestFailure(ITestResult result) 
	{
		if (result.getStatus() == ITestResult.FAILURE) {
			   test.log(Status.FAIL, "Failed Test Case is: "+result.getInstance().getClass().getSimpleName()+"--"+ result.getName());
//			   test.log(Status.FAIL,
//			     MarkupHelper.createLabel(result.getThrowable() + " - Test Case Failed", ExtentColor.RED));
//
			   String pathString=null;
			try {
				pathString ="."+ Utility.ScreenShot(result.getName());
			} catch (Exception e) {
				e.printStackTrace();
			}
			   test.addScreenCaptureFromPath(pathString);
			   
			  }
	 }

	@Override
	public void onTestSkipped(ITestResult result) 
	{
		
		
	}
	
	

}
