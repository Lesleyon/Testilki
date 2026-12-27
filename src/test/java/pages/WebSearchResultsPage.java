package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class WebSearchResultsPage {
    private WebDriver driver;

    private By articleTitle = By.id("firstHeading");
    private By articleContent = By.id("mw-content-text");

    public WebSearchResultsPage(WebDriver driver) {
        this.driver = driver;
    }

    public boolean isArticleContentDisplayed() {
        return driver.findElement(articleContent).isDisplayed();
    }

    public String getArticleTitle() {
        return driver.findElement(articleTitle).getText();
    }
}