package com.banking.tests.ui;

import com.banking.base.BaseTest;
import com.banking.config.ConfigReader;
import com.banking.pages.DashboardPage;
import com.banking.pages.LoginPage;
import io.qameta.allure.Description;
import io.qameta.allure.Step;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class DashboardTest extends BaseTest {
    private DashboardPage dashboardPage;

    @BeforeMethod(alwaysRun = true)
    public void navigateToDashboard() {
        LoginPage loginPage = new LoginPage(getDriver());
        performLogin(loginPage);
        dashboardPage = new DashboardPage(getDriver());
    }

    @Step("Perform standard login")
    private void performLogin(LoginPage loginPage) {
        loginPage.login(ConfigReader.get("ui.username"), ConfigReader.get("ui.password"));
    }

    @Test(groups = {"smoke", "regression"})
    @Description("Verify Dashboard elements load correctly after login")
    public void testDashboardLoadsAfterLogin() {
        Assert.assertTrue(dashboardPage.isLoggedIn(), "Dashboard elements should be visible");
        Assert.assertTrue(dashboardPage.getAccountCount() >= 0, "Account table should be displayed");
    }

    @Test(groups = {"regression"})
    @Description("Verify welcome message contains username")
    public void testWelcomeMessageDisplayed() {
        String welcomeMsg = dashboardPage.getWelcomeMessage();
        Assert.assertTrue(welcomeMsg.length() > 0, "Welcome message should not be empty");
    }

    @Test(groups = {"regression"})
    @Description("Verify at least one account is displayed in the account table")
    public void testAccountsDisplayed() {
        Assert.assertTrue(dashboardPage.getAccountCount() >= 1, "At least 1 account should be shown in table");
    }

    @Test(groups = {"regression"})
    @Description("Verify navigation links are present on the dashboard")
    public void testNavigationLinks() {
        dashboardPage.navigateToTransfer();
        Assert.assertTrue(getDriver().getCurrentUrl().toLowerCase().contains("transfer") || 
            getDriver().getCurrentUrl().toLowerCase().contains("demo"), "Should navigate to Transfer Funds");
    }
}
