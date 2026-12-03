package Tests;

import Base.BaseTest;
import Pages.OneWayeSearchListPage;
import Pages.TranspotationPage;
import org.testng.annotations.Test;

public class FerryOneWayTripTest extends BaseTest {

    @Test
    public void transportationFerryOneWayBookingTest() {

        TranspotationPage transportationPage = new TranspotationPage(driver);

        transportationPage.clickCookies();

        transportationPage.clickFerryButton();

        transportationPage.clickOneWayTrip();

        captureScreenshot("select_Ferry_OneWay_Trip_search");

        transportationPage.selectOrigin("Victoria");

        transportationPage.selectDepartDate("20/02/2027");

        // Adults = 1, Children = 1, Child Age = 1
        transportationPage.selectPassengers("2", "1", "5");

        captureScreenshot("add_all_data");

        transportationPage.clickGetStarted();

        // Switch to new booking tab
        transportationPage.switchToBookingTab();

        captureScreenshot("Booking_Page");

        // The driver is already focused on the newly opened search-results tab.
        // Do not call switchToNextTab() here: that method would switch back to
        // the original transportation tab.
        OneWayeSearchListPage searchListPage =
                new OneWayeSearchListPage(driver);


    }
}
