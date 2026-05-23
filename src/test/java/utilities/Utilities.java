package utilities;

import java.text.SimpleDateFormat;
import java.util.Date;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class Utilities
{
    public static ExtentReports getReport()
    {
        String timeStamp = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date());

        String reportPath = System.getProperty("user.dir")
                + "/Reports/Test-Report-" + timeStamp + ".html";

        ExtentSparkReporter sparkReporter = new ExtentSparkReporter(reportPath);

        sparkReporter.config().setReportName("OrangeHRM Automation Report");
        sparkReporter.config().setDocumentTitle("Automation Testing");

        ExtentReports extent = new ExtentReports();

        extent.attachReporter(sparkReporter);

        extent.setSystemInfo("Tester", "Chetan Kamble");
        extent.setSystemInfo("Environment", "QA");
        extent.setSystemInfo("OS", "Windows");

        return extent;
    }
}