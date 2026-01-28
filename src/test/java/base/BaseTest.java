package base;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import pages.HomePage;
import pages.LoginPage;
import utils.TestData;
import java.io.File;
import org.apache.commons.io.FileUtils;
import java.io.IOException;
import java.net.URL;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class BaseTest {

    protected AndroidDriver driver;

    @BeforeClass(alwaysRun = true)
    public void setUp() throws Exception {
        UiAutomator2Options options = new UiAutomator2Options()
                .setPlatformName("Android")
                .setAutomationName("UiAutomator2")
                .setDeviceName(TestData.DEVICE_NAME)
                .setUdid(TestData.UDID)
                .setApp(TestData.APK_PATH)
                .setNoReset(true) // keeps app state
                .setNewCommandTimeout(Duration.ofSeconds(300));

        // optional timeouts (keep if needed)
        options.setCapability("uiautomator2ServerLaunchTimeout", 60000);
        options.setCapability("adbExecTimeout", 60000);

        driver = new AndroidDriver(new URL(TestData.APPIUM_SERVER_URL), options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
    }

    public String takeScreenshot(String testMethodName) {
        // Ensure driver implements TakesScreenshot
        if (!(driver instanceof TakesScreenshot)) {
            return null;
        }
        // Build a timestamped filename
        String timestamp = LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
        String fileName = testMethodName + "_" + timestamp + ".png";
        // Resolve the screenshots directory relative to the project root
        File screenshotsDir = new File("screenshots");
        if (!screenshotsDir.exists()) {
            screenshotsDir.mkdirs(); // create if missing
        }
        File destFile = new File(screenshotsDir, fileName);
        try {
            // Capture and copy the screenshot
            File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            FileUtils.copyFile(srcFile, destFile);
            return destFile.getAbsolutePath();
        } catch (IOException e) {
            e.printStackTrace(); // you could also log this with a logger
            return null;
        }
    }

    /**
     * We do NOT relaunch the app.
     * We only make sure we're on Login screen:
     * - If Home is visible -> logout (optional) OR back until login
     * - If already login -> just clear fields in @BeforeMethod
     */
    protected void ensureOnLoginScreen() {
        HomePage home = new HomePage(driver);
        LoginPage login = new LoginPage(driver);

        if (login.isVisible())
            return;

        // If you have Home after noReset -> try logout (recommended if available)
        if (home.isVisible()) {
            home.tryLogout(); // if logout not available, it will just do nothing
        }

        // Fallback: back a few times to reach login
        for (int i = 0; i < 4; i++) {
            if (login.isVisible())
                return;
            try {
                driver.navigate().back();
            } catch (Exception ignored) {
            }
        }
    }

    @AfterClass(alwaysRun = true)
    public void tearDown() {
        if (driver != null)
            driver.quit();
    }
}
