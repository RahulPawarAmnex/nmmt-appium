package utils;

import io.appium.java_client.android.AndroidDriver;

public class AppActions {

    public static void relaunchApp(AndroidDriver driver) {
        driver.terminateApp("com.app.astc_commuter");
        driver.activateApp("com.app.astc_commuter");
    }

    public static void back(AndroidDriver driver, int times) {
        for (int i = 0; i < times; i++) {
            driver.navigate().back();
        }
    }
}
