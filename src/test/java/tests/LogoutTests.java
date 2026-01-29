package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.LoginPage;
import pages.MorePage;

public class LogoutTests extends BaseTest {

    @BeforeMethod
    public void ensureLoggedIn() {
        loginIfNeeded();
    }

    @Test(priority = 300)
    public void logout_shouldRedirectToLogin() {
        HomePage home = new HomePage(driver);
        Assert.assertTrue(home.isVisible(), "Not on Home screen before logout");

        MorePage more = new MorePage(driver);
        more.logout();

        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
        }

        LoginPage login = new LoginPage(driver);
        Assert.assertTrue(login.isVisible(), "Not redirected to Login screen after logout");
    }
}
