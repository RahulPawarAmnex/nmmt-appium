package utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {

    private static ExtentReports extent;

    public static ExtentReports getExtent() {

        if (extent == null) {

            ExtentSparkReporter spark = new ExtentSparkReporter("target/extent-report.html");

            spark.config().setReportName("NMMT Automation Report");
            spark.config().setDocumentTitle("NMMT Mobile Test Report");

            extent = new ExtentReports();
            extent.attachReporter(spark);

            extent.setSystemInfo("Executed By", "Rahul P.");
            extent.setSystemInfo("Platform", "Android");
            extent.setSystemInfo("Automation Tool", "Appium");
            extent.setSystemInfo("Framework", "TestNG");
            extent.setSystemInfo("OS", System.getProperty("os.name"));
        }

        return extent;
    }
}
