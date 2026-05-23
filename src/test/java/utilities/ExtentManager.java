package utilities;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager
{
    static ExtentReports extent;

    public static ExtentReports getReport()
    {
        if(extent == null)
        {
            String path = System.getProperty("user.dir") + "/Reports/report.html";

            ExtentSparkReporter spark = new ExtentSparkReporter(path);

            spark.config().setReportName("OrangeHRM Automation Report");
            spark.config().setDocumentTitle("Automation Test Report");

            extent = new ExtentReports();

            extent.attachReporter(spark);

            extent.setSystemInfo("Tester", "Chetan Kamble");
            extent.setSystemInfo("Environment", "QA");
            extent.setSystemInfo("Browser", "Chrome");
        }

        return extent;
    }
}