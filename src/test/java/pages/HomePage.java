package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

public class HomePage {

    private final AndroidDriver driver;

    // ✅ Home screen locator
    private final By homeMarker = AppiumBy.xpath(
            "//android.widget.FrameLayout[@resource-id='android:id/content']/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View[3]");

    // Optional logout locators (only if you have logout)
    private final By menuBtn = AppiumBy.accessibilityId("More");
    private final By logoutBtn = AppiumBy.accessibilityId("Logout");
    private final By logoutConfirmBtn = AppiumBy.accessibilityId("Yes");

    private final By greetingText = AppiumBy.androidUIAutomator(
            "new UiSelector().descriptionStartsWith(\"Good\")"); // Good Afternoon/Good Morning
    // Username (primary validation)
    // private final By userNameText = AppiumBy.androidUIAutomator("new
    // UiSelector().descriptionContains(\"Rahul\")");

    private final By scheduledTicketTitle = AppiumBy.androidUIAutomator(
            "new UiSelector().description(\"Scheduled Ticket\")");

    private final By scheduledTicketEmpty = AppiumBy.androidUIAutomator(
            "new UiSelector().description(\"No scheduled ticket found\")");

    private final By nearbyStopsTitle = AppiumBy.androidUIAutomator(
            "new UiSelector().description(\"Nearby Stops\")");

    private final By favoriteRoutesTitle = AppiumBy.androidUIAutomator(
            "new UiSelector().description(\"Favorite Routes\")");

    private final By favoriteRoutesEmpty = AppiumBy.androidUIAutomator(
            "new UiSelector().description(\"No favorite routes\")");

    private final By viewAllBtn = AppiumBy.androidUIAutomator(
            "new UiSelector().description(\"View All\")");

    // Tiles
    private final By quickTicketTile = AppiumBy.accessibilityId("Quick Ticket");
    private final By planJourneyTile = AppiumBy.androidUIAutomator(
            "new UiSelector().descriptionContains(\"Plan Journey\")");
    private final By nearbyAttractionTile = AppiumBy.accessibilityId("Near by Attraction");

    // Bottom nav (based on your screenshot)
    private final By navHome = AppiumBy.accessibilityId("Home");
    private final By navMyTicket = AppiumBy.accessibilityId("My Ticket");
    private final By navMyPass = AppiumBy.accessibilityId("My Pass");
    private final By navMore = AppiumBy.accessibilityId("More");

    // Constructor
    public HomePage(AndroidDriver driver) {
        this.driver = driver;
    }

    public boolean isVisible() {
        try {
            return driver.findElement(homeMarker).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isGreetingVisible() {
        return isDisplayed(greetingText);
    }

    public boolean isScheduledTicketVisible() {
        return isDisplayed(scheduledTicketTitle);
    }

    public boolean isScheduledTicketEmptyVisible() {
        return isDisplayed(scheduledTicketEmpty);
    }

    public boolean isNearbyStopsVisible() {
        return isDisplayed(nearbyStopsTitle);
    }

    public boolean isFavoriteRoutesVisible() {
        return isDisplayed(favoriteRoutesTitle);
    }

    public boolean isFavoriteRoutesEmptyVisible() {
        return isDisplayed(favoriteRoutesEmpty);
    }

    public boolean isQuickTilesVisible() {
        return isDisplayed(quickTicketTile) && isDisplayed(planJourneyTile) && isDisplayed(nearbyAttractionTile);
    }

    public void openQuickTicket() {
        driver.findElement(quickTicketTile).click();
    }

    public void openPlanJourney() {
        utils.WaitUtils.waitUntilClickable(driver, planJourneyTile, 10);
        driver.findElement(planJourneyTile).click();
    }

    public void openNearbyAttraction() {
        driver.findElement(nearbyAttractionTile).click();
    }

    public void tapViewAll() {
        driver.findElement(viewAllBtn).click();
    }

    // bottom nav actions
    public void goHomeTab() {
        driver.findElement(navHome).click();
    }

    public void goMyTicketTab() {
        driver.findElement(navMyTicket).click();
    }

    public void goMyPassTab() {
        driver.findElement(navMyPass).click();
    }

    public void goMoreTab() {
        driver.findElement(navMore).click();
    }

    // helper
    private boolean isDisplayed(By by) {
        try {
            return driver.findElement(by).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /** Optional: if you don't have logout, this will safely do nothing. */
    public void tryLogout() {
        try {
            driver.findElement(menuBtn).click();
            Thread.sleep(500);
            driver.findElement(logoutBtn).click();
            Thread.sleep(800);
            driver.findElement(logoutConfirmBtn).click();
        } catch (Exception ignored) {
        }
    }
}
