package com.banking.tests.ui;

import com.banking.base.BaseTest;
import com.banking.config.ConfigReader;
import com.banking.pages.DashboardPage;
import com.banking.pages.LoginPage;
import io.qameta.allure.Description;
import io.qameta.allure.Step;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test(groups = {"smoke", "regression"})
    @Description("Verify successful login with valid credentials")
    public void testValidLogin() {
        LoginPage loginPage = new LoginPage(getDriver());
        login(loginPage, ConfigReader.get("ui.username"), ConfigReader.get("ui.password"));

        DashboardPage dashboardPage = new DashboardPage(getDriver());
        Assert.assertTrue(dashboardPage.isLoggedIn(), "User should be logged in after valid credentials");
    }

    @Test(groups = {"regression"})
    @Description("Verify login fails with invalid credentials")
    public void testInvalidLogin() {
        LoginPage loginPage = new LoginPage(getDriver());
        login(loginPage, "wronguser", "wrongpass");

        Assert.assertTrue(loginPage.getErrorMessage().length() > 0, "Error message should be displayed");
        Assert.assertTrue(loginPage.isLoginPageDisplayed(), "User should remain on login page");
    }

    @Test(groups = {"regression"})
    @Description("Verify login fails with empty username")
    public void testEmptyUsernameLogin() {
        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.clearAndLogin("", ConfigReader.get("ui.password"));

        Assert.assertTrue(loginPage.getErrorMessage().length() > 0, "Validation error should be shown for empty username");
    }

    @Test(groups = {"regression"})
    @Description("Verify login fails with empty password")
    public void testEmptyPasswordLogin() {
        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.clearAndLogin(ConfigReader.get("ui.username"), "");

        Assert.assertTrue(loginPage.getErrorMessage().length() > 0, "Validation error should be shown for empty password");
    }

    @Test(groups = {"smoke", "regression"})
    @Description("Verify successful logout after login")
    public void testLoginAndLogout() {
        LoginPage loginPage = new LoginPage(getDriver());
        login(loginPage, ConfigReader.get("ui.username"), ConfigReader.get("ui.password"));

        DashboardPage dashboardPage = new DashboardPage(getDriver());
        dashboardPage.clickLogout();

        Assert.assertTrue(loginPage.isLoginPageDisplayed(), "User should be redirected back to login page");
    }

    @Step("Login with username: {0} and password: {1}")
    private void login(LoginPage loginPage, String username, String password) {
        loginPage.login(username, password);
    }
}
