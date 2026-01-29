package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.LoginPage;
import utils.TestData;

public class LoginTests extends BaseTest {

    @BeforeMethod(alwaysRun = true)
    public void beforeEach() {
        ensureOnLoginScreen(); // no relaunch, just ensure login screen
        LoginPage lp = new LoginPage(driver);
        if (lp.isVisible())
            lp.clearAll(); // refresh data only
    }

    // ---------------------- NEGATIVE (run first) ----------------------

    @Test(priority = 1)
    public void emptyUsername_emptyPassword_shouldNotLogin() {
        LoginPage lp = new LoginPage(driver);
        lp.tapLogin();
        assertStillOnLogin("Empty username/password should not login");
    }

    @Test(priority = 2)
    public void validUsername_emptyPassword_shouldNotLogin() {
        LoginPage lp = new LoginPage(driver);
        lp.typeUsername(TestData.VALID_USER);
        lp.tapLogin();
        assertStillOnLogin("Valid username + empty password should not login");
    }

    @Test(priority = 3)
    public void emptyUsername_validPassword_shouldNotLogin() {
        LoginPage lp = new LoginPage(driver);
        lp.typePassword(TestData.VALID_PASSWORD);
        lp.tapLogin();
        assertStillOnLogin("Empty username + valid password should not login");
    }

    @Test(priority = 4)
    public void invalidCredentials_shouldNotLogin() {
        LoginPage lp = new LoginPage(driver);
        lp.login("9999999999", "wrongpass");
        assertStillOnLogin("Invalid credentials should not login");
    }

    @Test(priority = 5)
    public void spacesOnly_shouldNotLogin() {
        LoginPage lp = new LoginPage(driver);
        lp.login(" ", " ");
        assertStillOnLogin("Spaces should not login");
    }

    @Test(priority = 6)
    public void invalidUsernameFormat_shouldNotLogin() {
        LoginPage lp = new LoginPage(driver);
        lp.login("abcd@", "123456");
        assertStillOnLogin("Invalid username format should not login");
    }

    private void assertStillOnLogin(String message) {
        LoginPage lp = new LoginPage(driver);
        Assert.assertTrue(lp.isVisible(), message);
    }

    // ---------------------- POSITIVE (run after negative) ----------------------

    @Test(priority = 100)
    public void validLogin_shouldGoToHome() {
        LoginPage lp = new LoginPage(driver);
        lp.login(TestData.VALID_USER, TestData.VALID_PASSWORD);
        HomePage home = new HomePage(driver);
        Assert.assertTrue(home.isVisible(), "User did not reach Home after valid login");
    }
}
