package tests;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import pages.MobileMainPage;

import java.net.MalformedURLException;
import java.net.URL;

public class MobileTests {
    private AndroidDriver driver;
    private MobileMainPage mainPage;
    @BeforeClass
    public void setUp() {
        UiAutomator2Options options = new UiAutomator2Options();
        options.setPlatformName("Android");
        options.setDeviceName("emulator-5554");
        options.setAppPackage("org.wikipedia");
        options.setAppActivity(".main.MainActivity");
        options.setAutomationName("UiAutomator2");
        options.setNoReset(true);

        try {
            driver = new AndroidDriver(new URL("http://127.0.0.1:4723"), options);
        } catch (MalformedURLException e) {
            throw new RuntimeException(e);
        }
        mainPage = new MobileMainPage(driver);
    }

    @Test
    public void testMainScreenDisplayed() {
        Assert.assertTrue(mainPage.isSearchContainerDisplayed(),
                "Search tab should be displayed on main screen");
    }

    @Test
    public void testSearchAndOpenArticle() {
        mainPage.goToHome();
        mainPage.openSearch();
        Assert.assertTrue(mainPage.isSearchScreenOpened(),
                "Search screen should be opened");
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}