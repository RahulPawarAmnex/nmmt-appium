package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;

public class HomeTileNavigationTests extends BaseTest {

    @org.testng.annotations.BeforeMethod
    public void ensureLogin() {
        loginIfNeeded();
    }

    @Test(priority = 210)
    public void quickticket_shouldOpen_andBackToHome() {
        HomePage home = new HomePage(driver);
        Assert.assertTrue(home.isVisible(), "Home not visible");

        home.openQuickTicket();
        sleep(3000);
        driver.navigate().back();

        Assert.assertTrue(home.isVisible(), "Not returned to Home after Quick Link");
    }

    @Test(priority = 211)
    public void planJourney_shouldOpen_andBackToHome() {
        HomePage home = new HomePage(driver);
        Assert.assertTrue(home.isVisible(), "Home not visible");

        home.openPlanJourney();
        sleep(3000);
        driver.navigate().back();

        Assert.assertTrue(home.isVisible(), "Not returned to Home after Trip Journey");
    }

    @Test(priority = 212)
    public void nearbyattraction_shouldOpen_andBackToHome() {
        HomePage home = new HomePage(driver);
        Assert.assertTrue(home.isVisible(), "Home not visible");

        home.openNearbyAttraction();
        sleep(3000);
        driver.navigate().back();

        Assert.assertTrue(home.isVisible(), "Not returned to Home after Nearby Attraction");
    }

    @Test(priority = 213)
    public void favoriteRoutes_viewAll_shouldOpen_andBackToHome() {
        HomePage home = new HomePage(driver);
        Assert.assertTrue(home.isVisible(), "Home not visible");

        home.tapViewAll();
        sleep(3000);
        // driver.navigate().back();

        Assert.assertTrue(home.isVisible(), "Not returned to Home after View All");
    }

    private void sleep(long ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException ignored) {
        }
    }
}
