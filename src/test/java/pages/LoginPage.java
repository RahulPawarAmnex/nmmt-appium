package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

public class LoginPage {

    private final AndroidDriver driver;

    private final By username = AppiumBy.androidUIAutomator(
            "new UiSelector().className(\"android.widget.EditText\").instance(0)");

    private final By password = AppiumBy.androidUIAutomator(
            "new UiSelector().className(\"android.widget.EditText\").instance(1)");

    private final By loginBtn = AppiumBy.accessibilityId("Login");

    public LoginPage(AndroidDriver driver) {
        this.driver = driver;
    }

    public boolean isVisible() {
        try {
            return driver.findElement(loginBtn).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void clearAll() {
        try {
            driver.findElement(username).click();
            driver.findElement(username).clear();
        } catch (Exception ignored) {
        }

        try {
            driver.findElement(password).click();
            driver.findElement(password).clear();
        } catch (Exception ignored) {
        }
    }

    public void typeUsername(String value) {
        driver.findElement(username).click();
        driver.findElement(username).clear();
        driver.findElement(username).sendKeys(value);
    }

    public void typePassword(String value) {
        driver.findElement(password).click();
        driver.findElement(password).clear();
        driver.findElement(password).sendKeys(value);
    }

    public void tapLogin() {
        try {
            if (driver.isKeyboardShown()) {
                driver.hideKeyboard();
            }
        } catch (Exception ignored) {
        }
        driver.findElement(loginBtn).click();
        sleep(2000); // pause for navigation
    }

    public void login(String user, String pass) {
        typeUsername(user);
        typePassword(pass);
        tapLogin();
    }

    private void sleep(long ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException ignored) {
        }
    }
}
