package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;

public class BottomNavTests extends BaseTest {

    @org.testng.annotations.BeforeMethod
    public void ensureLogin() {
        loginIfNeeded();
    }

    @Test(priority = 220)
    public void bottomNav_shouldSwitchTabs_andReturnHome() {
        HomePage home = new HomePage(driver);
        Assert.assertTrue(home.isVisible(), "Home not visible");

        home.goMyTicketTab();
        sleep(1000);

        home.goMyPassTab();
        sleep(1000);

        home.goMoreTab();
        sleep(1000);

        home.goHomeTab();
        sleep(1000);

        Assert.assertTrue(home.isVisible(), "Home not visible after returning from tabs");
    }

    private void sleep(long ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException ignored) {
        }
    }
}
