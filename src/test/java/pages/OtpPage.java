package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import utils.WaitUtils;

public class OtpPage {

    private final AndroidDriver driver;

    private final By verifyOtpBtn = AppiumBy.accessibilityId("Verify OTP");
    private final By otpFirstBox = AppiumBy.className("android.widget.EditText"); // simplest

    public OtpPage(AndroidDriver driver) {
        this.driver = driver;
    }

    public boolean isOtpVisible() {
        return WaitUtils.isPresent(driver, verifyOtpBtn);
    }

    public void enterOtp(String otp) {
        // Many apps accept typing OTP in first box and auto-fills the rest
        WaitUtils.visible(driver, otpFirstBox, 10).click();
        driver.findElement(otpFirstBox).sendKeys(otp);
    }

    public void tapVerifyOtp() {
        driver.findElement(verifyOtpBtn).click();
    }
}
