package Utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ExtendReportManager {

    private static ExtentReports extent;


    public static ExtentReports createInstance() {


        if (extent == null) {


            // Generate current date and time
            String timestamp = LocalDateTime.now()
                    .format(DateTimeFormatter.ofPattern(
                            "yyyy-MM-dd_HH-mm-ss"));


            // Create a unique report filename
            String reportPath = "reports/ExtentReport_"
                    + timestamp + ".html";


            // Create HTML report
            ExtentSparkReporter spark =
                    new ExtentSparkReporter(reportPath);


            // Configure report
            spark.config().setDocumentTitle(
                    "Automation Test Report");


            spark.config().setReportName(
                    "Selenium POM Framework - No Listener Version");


            // Initialize Extent Reports
            extent = new ExtentReports();


            // Attach HTML reporter
            extent.attachReporter(spark);


            // Add system information
            extent.setSystemInfo("Tester", "QA Engineer");
            extent.setSystemInfo("Environment", "Test");


            System.out.println("Report Path: " + reportPath);
        }


        return extent;
    }
}
