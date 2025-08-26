
/**
 * @author ${Kartik Gavhale}
 *
 * ${Automation}
 */
package cc.altius.utility;

import java.util.Date;

import org.apache.log4j.Logger;
import org.apache.log4j.PropertyConfigurator;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import cc.altius.base.Readconfig;

public class ExtentReport {
	public static ExtentSparkReporter spark;
	public static ExtentReports extent;//combine result or usedto configure report
	public static ExtentTest test;
	public static Logger log;
	

	public static void setExtent() {
		Readconfig rc = new Readconfig();
		Date d = new Date();
		String date = d.toString().replace(":", "_");
		spark = new ExtentSparkReporter("./ExtentReport/" + date + ".html");
		spark.config().setDocumentTitle("QA reports");
		spark.config().setReportName(rc.getProjectName());
		spark.config().setTheme(Theme.STANDARD);

		extent = new ExtentReports();
		extent.attachReporter(spark);

		
		extent.setSystemInfo("OS", "Linux");
		extent.setSystemInfo("ProjectName", rc.getProjectName());
		extent.setSystemInfo("Department", "QA");
		extent.setSystemInfo("Tester", rc.getQAName());

		log = Logger.getLogger("base");
		PropertyConfigurator.configure("log4j.properties");
		log.info("Suite Started");

	}

	public static void endReport() {
		extent.flush();//save the report
		log.info("Suites Finished");

	}
}
