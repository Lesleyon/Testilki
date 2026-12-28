package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class WebHomePage {
    private WebDriver driver;

    private By searchInput = By.name("search");
    private By mainLogo = By.className("mw-logo");
    private By searchButton = By.cssSelector("button.cdx-search-input__end-button, button[aria-label='Search']");

    public WebHomePage(WebDriver driver) {
        this.driver = driver;
    }

    public void open() {
        driver.get("https://en.wikipedia.org/");
    }

    public void search(String query) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(searchInput));
        driver.findElement(searchInput).sendKeys(query, Keys.ENTER);
    }

    public boolean isLogoDisplayed() {
        return driver.findElement(mainLogo).isDisplayed();
    }

    public boolean isMenuDisplayed() {
        return driver.findElement(searchInput).isDisplayed();
    }

    public String getTitle() {
        return driver.getTitle();
    }
}