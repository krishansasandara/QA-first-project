
package Tests;

import Base.BaseTest;
import Pages.TranspotationPage;
import org.testng.annotations.Test;

public class PackageTest extends BaseTest {

    @Test
    public void transportationPackageBookingTest() {

        TranspotationPage transportationPage = new TranspotationPage(driver);

        transportationPage.clickCookies();

        transportationPage.clickPackageButton();

        captureScreenshot("select_package_search");

        transportationPage.selectOrigin("Victoria");

        transportationPage.selectDepartDate("31/12/2026");

        transportationPage.selectReturnDate("01/01/2027");

        // Adults = 1, Children = 1, Child Age = 1
        transportationPage.selectPassengers("1", "1", "5");
        captureScreenshot("add_search_data");

        transportationPage.clickGetStarted();
    }

}
