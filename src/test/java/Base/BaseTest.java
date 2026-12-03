package Base;

import Utils.ExtendReportManager;
import Utils.screenshotUtil;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import java.lang.reflect.Method;

public class BaseTest {

    protected WebDriver driver;
    protected static ExtentReports extent;
    protected ExtentTest test;


    // Initialize Extent Report before the suite
    @BeforeSuite
    public void setUpReport() {


        extent = ExtendReportManager.createInstance();
    }


    // Run before every test method
    @BeforeMethod
    public void setUp(Method method) {


        // Create report entry using the test method name
        test = extent.createTest(method.getName());


        // Launch browser
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.frs-clipper.com/");


        test.info("Browser launched successfully");
    }


    // Run after every test method
    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {


        // If the test fails
        if (result.getStatus() == ITestResult.FAILURE) {


            // Record actual error in the report
            test.fail(result.getThrowable());


            // Capture failure screenshot
            captureScreenshot("Failure_Screenshot");


        }


        // If the test passes
        else if (result.getStatus() == ITestResult.SUCCESS) {


            test.pass("Test Passed Successfully");


            // Capture success screenshot
            captureScreenshot("Success_Screenshot");


        }


        // If the test is skipped
        else if (result.getStatus() == ITestResult.SKIP) {


            test.skip("Test Skipped");
        }


        // Close the browser
//        if (driver != null) {
//            driver.quit();
//        }
    }


    // Reusable method to capture and attach screenshots
    public void captureScreenshot(String screenshotName) {


        try {


            String path = screenshotUtil.takeScreenshot(
                    driver, screenshotName);


            test.info(screenshotName)
                    .addScreenCaptureFromPath(path);


        } catch (Exception e) {


            System.out.println("Screenshot capture failed");
        }
    }


    // Generate HTML report after all tests
    @AfterSuite(alwaysRun = true)
    public void tearDownReport() {


        extent.flush();
    }
}
