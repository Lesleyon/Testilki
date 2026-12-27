package tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import pages.WebHomePage;
import pages.WebSearchResultsPage;

public class WebTests {
    private WebDriver driver;
    private WebHomePage homePage;
    private WebSearchResultsPage resultsPage;

    @BeforeClass
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        homePage = new WebHomePage(driver);
        resultsPage = new WebSearchResultsPage(driver);
    }

    @Test
    public void testHomePageElementsDisplayed() {
        homePage.open();
        Assert.assertTrue(homePage.isLogoDisplayed(), "Logo should be displayed");
        Assert.assertTrue(homePage.isMenuDisplayed(), "Menu should be displayed");
    }

    @Test
    public void testHomePageTitle() {
        homePage.open();
        Assert.assertTrue(homePage.getTitle().contains("Wikipedia"),
                "Title should contain Wikipedia");
    }

    @Test
    public void testSearchReturnsResults() {
        homePage.open();
        homePage.search("Java");
        Assert.assertTrue(resultsPage.isArticleContentDisplayed(),
                "Search results should be displayed");
    }

    @Test
    public void testOpenArticleFromSearch() {
        homePage.open();
        homePage.search("Java programming language");
        try {
            Thread.sleep(2000); // даём Wikipedia догрузиться
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        Assert.assertTrue(resultsPage.getArticleTitle().length() > 0,
                "Article title should not be empty");
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}