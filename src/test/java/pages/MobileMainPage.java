package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class MobileMainPage {
    private AndroidDriver driver;
    private WebDriverWait wait;

    private By searchTab = AppiumBy.androidUIAutomator("new UiSelector().text(\"Search\")");
    private By searchInput = AppiumBy.androidUIAutomator("new UiSelector().className(\"android.widget.EditText\")");
    private By firstResult = AppiumBy.androidUIAutomator("new UiSelector().textContains(\"Java\")");
    private By homeTab = AppiumBy.androidUIAutomator("new UiSelector().text(\"Home\")");

    public MobileMainPage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public boolean isSearchContainerDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(searchTab)).isDisplayed();
    }

    public void goToHome() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(homeTab)).click();
    }

    public void openSearch() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(searchTab)).click();
    }

    public void typeSearch(String query) {
        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(searchInput));
        input.sendKeys(query);
    }

    public void clickFirstResult() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(firstResult)).click();
    }

    public boolean isSearchScreenOpened() {
        return driver.getCurrentPackage().equals("org.wikipedia");
    }
}