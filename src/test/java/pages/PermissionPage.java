package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import utils.WaitUtils;

public class PermissionPage {

    private final AndroidDriver driver;

    private final By allowWhileUsingApp = AppiumBy
            .id("com.android.permissioncontroller:id/permission_allow_foreground_only_button");

    public PermissionPage(AndroidDriver driver) {
        this.driver = driver;
    }

    public boolean isLocationPopupVisible() {
        return WaitUtils.isPresent(driver, allowWhileUsingApp);
    }

    public void allowWhileUsingApp() {
        driver.findElement(allowWhileUsingApp).click();
    }
}
