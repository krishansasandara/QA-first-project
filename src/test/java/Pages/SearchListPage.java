package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SearchListPage {

    WebDriver driver;
    WebDriverWait wait;

    private By packageButton(String packageTitle) {
        return By.xpath(
                "//*[normalize-space(.)='" + packageTitle + "']/ancestor::*[.//button[normalize-space()='BUILD TRIP']][1]//button[normalize-space()='BUILD TRIP']"
        );
    }

    public void clickPackageButton(String packageTitle) {

        WebElement button = wait.until(
                ExpectedConditions.elementToBeClickable(
                        packageButton(packageTitle)
                )
        );
        button.click();
    }


}
