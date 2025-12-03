package ExtendReports;

import java.time.LocalDateTime;

import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ToLearnExtendReports {
	@Test
	public void createReport()
	{
		 String dateTime = LocalDateTime.now().toString().replace(':', '-');
		
		ExtentSparkReporter spark = new ExtentSparkReporter("./htmlReports/ExtendReport_"+dateTime+".html");
		
		ExtentReports eReport = new ExtentReports();
		
		eReport.attachReporter(spark);
		
		ExtentTest test = eReport.createTest("createReport");
		
		test.log(Status.PASS, "Message Added into Report");
		
		eReport.flush();
		
		
		
	}

}
