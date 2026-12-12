package com.researchhub.tests;

import com.aventstack.extentreports.Status;
import com.researchhub.base.BaseTest;
import com.researchhub.pages.DashboardPage;
import com.researchhub.pages.WelcomePage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ResearchHubTests extends BaseTest {

    @Test(priority = 1, description = "1. Login with valid email and password")
    public void testValidLogin() {
        WelcomePage welcome = new WelcomePage(driver);
        DashboardPage dashboard = new DashboardPage(driver);

        test.log(Status.INFO, "Entering valid email and password");
        welcome.login("grishma@uni.edu", "securePass123");

        Assert.assertTrue(dashboard.isDashboardLoaded(), "Dashboard should be loaded after valid login");
        test.log(Status.PASS, "Successfully logged in and navigated to Dashboard");
    }

    @Test(priority = 2, description = "2. Login validation with empty fields")
    public void testEmptyFieldValidation() {
        WelcomePage welcome = new WelcomePage(driver);

        test.log(Status.INFO, "Submitting login form with empty fields");
        welcome.submitForm();

        Assert.assertTrue(welcome.isErrorMessageDisplayed(), "Validation error message should be displayed");
        test.log(Status.PASS, "Empty field validation error displayed as expected");
    }

    @Test(priority = 3, description = "3. Switch between Sign In and Sign Up form")
    public void testSwitchBetweenSignInAndSignUp() {
        WelcomePage welcome = new WelcomePage(driver);

        Assert.assertFalse(welcome.isFullNameFieldDisplayed(), "Full Name should not be visible in Sign In mode");

        test.log(Status.INFO, "Switching to Create Account (Sign Up) tab");
        welcome.switchToCreateAccount();
        Assert.assertTrue(welcome.isFullNameFieldDisplayed(), "Full Name should be visible in Sign Up mode");

        test.log(Status.INFO, "Switching back to Sign In tab");
        welcome.switchToSignIn();
        Assert.assertFalse(welcome.isFullNameFieldDisplayed(), "Full Name should be hidden again in Sign In mode");
        test.log(Status.PASS, "Successfully toggled between Sign In and Sign Up forms");
    }

    @Test(priority = 4, description = "4. One-click Quick Login using demo roles")
    public void testQuickLoginDemoRole() {
        WelcomePage welcome = new WelcomePage(driver);
        DashboardPage dashboard = new DashboardPage(driver);

        test.log(Status.INFO, "Clicking Research Fellow Quick Login button");
        welcome.clickQuickLoginResearcher();

        Assert.assertTrue(dashboard.isDashboardLoaded(), "Dashboard should load immediately on Quick Login");
        test.log(Status.PASS, "One-click Quick Login succeeded");
    }

    @Test(priority = 5, description = "5. Toggle Dark and Light mode")
    public void testToggleDarkAndLightMode() {
        WelcomePage welcome = new WelcomePage(driver);

        Assert.assertEquals(welcome.getCurrentTheme(), "light", "Default theme should be light");

        test.log(Status.INFO, "Toggling to Dark Mode");
        welcome.toggleTheme();
        Assert.assertEquals(welcome.getCurrentTheme(), "dark", "Theme should switch to dark");

        test.log(Status.INFO, "Toggling back to Light Mode");
        welcome.toggleTheme();
        Assert.assertEquals(welcome.getCurrentTheme(), "light", "Theme should switch back to light");
        test.log(Status.PASS, "Dark and Light mode toggle verified");
    }

    @Test(priority = 6, description = "6. User logout from the dashboard")
    public void testUserLogoutFromDashboard() {
        WelcomePage welcome = new WelcomePage(driver);
        DashboardPage dashboard = new DashboardPage(driver);

        test.log(Status.INFO, "Logging in via Quick Login");
        welcome.clickQuickLoginResearcher();
        Assert.assertTrue(dashboard.isDashboardLoaded(), "Dashboard should be loaded");

        test.log(Status.INFO, "Clicking Sign Out button");
        dashboard.logout();

        Assert.assertTrue(welcome.isLoginEmailDisplayed(), "User should be redirected to Welcome/Login page");
        test.log(Status.PASS, "User logged out successfully");
    }
}
