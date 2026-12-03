package Tests;

import Base.BaseTest;
import Pages.OneWayeSearchListPage;
import Pages.TranspotationPage;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.annotations.Test;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;


public class FerryRoundTripTest extends BaseTest {

    @Test
    public void transportationFerryRoundBookingTest() {

        TranspotationPage transportationPage = new TranspotationPage(driver);

        OneWayeSearchListPage oneWayeSearchListPage = new OneWayeSearchListPage(driver);

        transportationPage.clickCookies();

        transportationPage.clickFerryButton();

        transportationPage.clickRoundTrip();

        captureScreenshot("select_Ferry_Round_Trip_search");

        transportationPage.selectOrigin("Victoria");

        transportationPage.selectDepartDate("20/02/2027");

        transportationPage.selectReturnDate("21/02/2027");

        // Adults = 1, Children = 1, Child Age = 1
        transportationPage.selectPassengers("2", "1", "5");

        captureScreenshot("add_all_data");

        transportationPage.clickGetStarted();

        transportationPage.switchToBookingTab();

        oneWayeSearchListPage.selectPanoramaAdvanceFare();

        oneWayeSearchListPage.clickNextButton();









    }


}
