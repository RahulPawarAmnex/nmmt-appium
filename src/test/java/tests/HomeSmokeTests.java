package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;

public class HomeSmokeTests extends BaseTest {

    @Test(priority = 200)
    public void home_shouldShowMainSections() {
        HomePage home = new HomePage(driver);

        Assert.assertTrue(home.isVisible(), "Home screen not visible");
        Assert.assertTrue(home.isGreetingVisible(), "Greeting text not visible");

        Assert.assertTrue(home.isQuickTilesVisible(),
                "Quick tiles not visible (Quick Link/Trip Journey/Nearby Attraction)");
        Assert.assertTrue(home.isScheduledTicketVisible(), "Scheduled Ticket section missing");
        Assert.assertTrue(home.isNearbyStopsVisible(), "Nearby Stops section missing");
        Assert.assertTrue(home.isFavoriteRoutesVisible(), "Favorite Routes section missing");
    }

    @Test(priority = 201)
    public void home_shouldShowEmptyStates_whenNoData() {
        HomePage home = new HomePage(driver);

        Assert.assertTrue(home.isVisible(), "Home screen not visible");

        // as per your screenshot
        // Debug: Print page source if not visible
        if (!home.isVisible()) {
            System.out.println("DEBUG: Home not visible. Page Source:");
            System.out.println(driver.getPageSource());
        }

        Assert.assertTrue(home.isVisible(), "Home screen not visible");

        // as per your screenshot
        Assert.assertTrue(home.isScheduledTicketEmptyVisible(), "Scheduled Ticket empty state not visible");
        Assert.assertTrue(home.isFavoriteRoutesEmptyVisible(), "Favorite Routes empty state not visible");
    }
}
