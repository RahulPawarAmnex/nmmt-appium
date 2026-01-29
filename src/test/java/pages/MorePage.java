package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

public class MorePage {

    private final AndroidDriver driver;

    // Locators
    private final By logoutBtn = AppiumBy.accessibilityId("Logout");
    private final By logoutConfirmBtn = AppiumBy.accessibilityId("Yes");
    private final By menuBtn = AppiumBy.accessibilityId("More"); // Used to enter this page if needed

    public MorePage(AndroidDriver driver) {
        this.driver = driver;
    }

    public void logout() {
        try {
            // Check if we need to click "More" first, assuming we are on Home
            // But if we are already on 'More' tab (which is what MorePage represents), we
            // just logout.
            // However, the original code clicked 'menuBtn' (More) then 'logoutBtn'.
            // So we'll include opening the menu here for safety, or assume the user
            // navigates to it.
            // Following the original logic: click More -> click Logout -> click Yes.

            driver.findElement(menuBtn).click();
            Thread.sleep(500);

            // Scroll to Logout and click
            // Using UiScrollable to scroll until 'Logout' description is found
            try {
                driver.findElement(AppiumBy.androidUIAutomator(
                        "new UiScrollable(new UiSelector().scrollable(true)).scrollIntoView(new UiSelector().description(\"Logout\"))"));
            } catch (Exception e) {
                System.out.println("Could not scroll to Logout. Trying to find it directly.");
            }

            driver.findElement(logoutBtn).click();
            Thread.sleep(800);
            driver.findElement(logoutConfirmBtn).click();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
