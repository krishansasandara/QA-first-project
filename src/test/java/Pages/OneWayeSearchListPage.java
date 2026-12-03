package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class OneWayeSearchListPage {

    WebDriver driver;
    WebDriverWait wait;


    // Booking page locators
    By panoramaAdvanceFare = By.xpath(
            "//label[contains(@class,'package-label')][.//span[normalize-space()='Panorama Advance Fare']]"
    );

    By nextButton = By.xpath("//*[@id=\"TRPALTSELECT_0\"]");


    public OneWayeSearchListPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }


    public void selectPanoramaAdvanceFare() {

        WebElement element = wait.until(
                ExpectedConditions.elementToBeClickable(panoramaAdvanceFare)
        );

        element.click();
    }



    public void clickNextButton() {

        WebElement element = wait.until(
                ExpectedConditions.elementToBeClickable(nextButton)
        );

        element.click();
    }


}
