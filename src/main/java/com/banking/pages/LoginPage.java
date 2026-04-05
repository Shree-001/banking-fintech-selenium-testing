package com.banking.pages;

import com.banking.utils.WaitUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
    private WebDriver driver;

    @FindBy(name = "username")
    private WebElement usernameField;

    @FindBy(name = "password")
    private WebElement passwordField;

    @FindBy(css = "input[value='Log In']")
    private WebElement loginButton;

    @FindBy(css = "p.error")
    private WebElement errorMessage;

    @FindBy(css = "a[href*='register']")
    private WebElement registerLink;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void login(String username, String password) {
        WaitUtils.untilVisible(driver, usernameField, 10).sendKeys(username);
        WaitUtils.untilVisible(driver, passwordField, 10).sendKeys(password);
        WaitUtils.untilClickable(driver, loginButton, 10).click();
    }

    public String getErrorMessage() {
        try {
            return WaitUtils.untilVisible(driver, errorMessage, 5).getText();
        } catch (Exception e) {
            return "";
        }
    }

    public boolean isLoginPageDisplayed() {
        try {
            return WaitUtils.untilVisible(driver, registerLink, 10).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void clearAndLogin(String username, String password) {
        WaitUtils.untilVisible(driver, usernameField, 10).clear();
        usernameField.sendKeys(username);
        WaitUtils.untilVisible(driver, passwordField, 10).clear();
        passwordField.sendKeys(password);
        WaitUtils.untilClickable(driver, loginButton, 10).click();
    }
}
