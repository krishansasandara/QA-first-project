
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

        // Create report entry
        test = extent.createTest(method.getName());

        // Launch Chrome browser
        driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://www.frs-clipper.com/");

        test.info("Browser launched successfully");
    }


    // Run after every test method
    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {

        if (driver == null) {
            return;
        }

        try {

            // Check whether browser session is active
            boolean browserActive = isDriverActive();

            // If test fails
            if (result.getStatus() == ITestResult.FAILURE) {

                test.fail(result.getThrowable());

                if (browserActive) {
                    captureScreenshot("Failure_Screenshot");
                }
            }

            // If test passes
            else if (result.getStatus() == ITestResult.SUCCESS) {

                test.pass("Test Passed Successfully");

                if (browserActive) {
                    captureScreenshot("Success_Screenshot");
                }
            }

            // If test is skipped
            else if (result.getStatus() == ITestResult.SKIP) {

                test.skip("Test Skipped");
            }

        } finally {

//            // Close browser safely
//            if (isDriverActive()) {
//                driver.quit();
//            }

            driver = null;
        }
    }


    // Check whether WebDriver session is active
    private boolean isDriverActive() {

        try {

            if (driver != null) {

                driver.getWindowHandles();

                return true;
            }

        } catch (Exception e) {

            return false;
        }

        return false;
    }


    // Reusable screenshot method
    public void captureScreenshot(String screenshotName) {

        try {

            if (isDriverActive()) {

                String path = screenshotUtil.takeScreenshot(
                        driver,
                        screenshotName
                );

                test.info(screenshotName)
                        .addScreenCaptureFromPath(path);
            }

        } catch (Exception e) {

            System.out.println(
                    "Screenshot capture failed: " + e.getMessage()
            );
        }
    }


    // Generate HTML report after all tests
    @AfterSuite(alwaysRun = true)
    public void tearDownReport() {

        if (extent != null) {

            extent.flush();
        }
    }
}
