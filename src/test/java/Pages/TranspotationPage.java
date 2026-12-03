
package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;

public class TranspotationPage {

    WebDriver driver;
    WebDriverWait wait;

    By cookies = By.xpath("/html/body/div[8]/aside/div[1]/div/button[1]");
    By packageButton = By.xpath("//*[@id=\"c100500\"]/section/ul/li[5]");
    By ferryButton = By.xpath("//*[@id=\"c100500\"]/section/ul/li[1]");
    By ferryRoundTrip = By.xpath("//*[@id=\"ferries-form-type-1\"]");
    By ferryOneWayTrip = By.xpath("//*[@id=\"ferries-form-type-2\"]");
    By originDropdown = By.xpath("//*[@id=\"ferries-form-outbound-departure-port\"]");
    By departDate = By.xpath("//*[@id=\"ferries-form-outbound-departure-date\"]");
    By returnDate = By.xpath("//*[@id=\"ferries-form-inbound-departure-date\"]");
    By passengerDropdown = By.xpath("//*[@id=\"ferries-form-passengers\"]");
    By adultsField = By.xpath("//*[@id=\"ferries-form-adults\"]");
    By childrenField = By.xpath("//*[@id=\"ferries-form-children\"]");
    By child1Age = By.xpath("//*[@id=\"ferries-form-children-1\"]");
    By closePassenger = By.xpath("//*[@id=\"ferries-form\"]/fieldset[2]/div[7]/div/button");
    By bookNow = By.xpath("//*[@id=\"ferries-form\"]/fieldset[2]/div[8]/button");



    public TranspotationPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void clickCookies() {

        WebElement element = wait.until(
                ExpectedConditions.elementToBeClickable(cookies)
        );

        element.click();
    }


    public void clickPackageButton() {

        WebElement element = wait.until(
                ExpectedConditions.elementToBeClickable(packageButton)
        );

        element.click();
    }

    public void clickFerryButton() {

        WebElement element = wait.until(
                ExpectedConditions.visibilityOfElementLocated(ferryButton)
        );

        element.click();
    }

    public void clickRoundTrip(){

        WebElement element = wait.until(
                ExpectedConditions.visibilityOfElementLocated(ferryRoundTrip)
        );

        element.click();
    }

    public void clickOneWayTrip(){

        WebElement element = wait.until(
                ExpectedConditions.visibilityOfElementLocated(ferryOneWayTrip)
        );

        element.click();
    }




    public void selectOrigin(String origin) {

        WebElement element = wait.until(
                ExpectedConditions.visibilityOfElementLocated(originDropdown)
        );

        Select select = new Select(element);
        select.selectByVisibleText(origin.trim());
    }


    public void selectDepartDate(String date) {

        WebElement element = driver.findElement(departDate);

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].value = arguments[1];",
                element, date
        );

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].dispatchEvent(new Event('change', {bubbles:true}));",
                element
        );
    }


    public void selectReturnDate(String date) {

        WebElement element = driver.findElement(returnDate);

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].value = arguments[1];",
                element, date
        );

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].dispatchEvent(new Event('change', {bubbles:true}));",
                element
        );
    }



    public void selectPassengers(String adults, String children, String age1) {

        driver.findElement(passengerDropdown).click();

        driver.findElement(adultsField).clear();
        driver.findElement(adultsField).sendKeys(adults);

        driver.findElement(childrenField).clear();
        driver.findElement(childrenField).sendKeys(children);

        if (Integer.parseInt(children) > 0) {
            driver.findElement(child1Age).clear();
            driver.findElement(child1Age).sendKeys(age1);
        }

        WebElement closeButton = wait.until(
                ExpectedConditions.visibilityOfElementLocated(closePassenger)
        );

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].click();", closeButton
        );
    }


    public void clickGetStarted() {

        WebElement element = wait.until(
                ExpectedConditions.elementToBeClickable(bookNow)
        );

        element.click();

    }

    public void switchToBookingTab() {

        String parentWindow = driver.getWindowHandle();

        wait.until(ExpectedConditions.numberOfWindowsToBe(2));

        for (String window : driver.getWindowHandles()) {

            if (!window.equals(parentWindow)) {
                driver.switchTo().window(window);
                break;
            }
        }
    }





}
