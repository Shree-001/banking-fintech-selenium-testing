package com.banking.pages;

import com.banking.utils.WaitUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class DashboardPage {
    private WebDriver driver;

    @FindBy(css = "p.smallText")
    private WebElement welcomeMessage;

    @FindBy(css = "table#accountTable")
    private WebElement accountsTable;

    @FindBy(css = "table#accountTable tbody tr")
    private List<WebElement> accountRows;

    @FindBy(css = "a[href*='logout']")
    private WebElement logoutLink;

    @FindBy(css = "a[href*='transfer']")
    private WebElement transferLink;

    @FindBy(css = "a[href*='billpay']")
    private WebElement billPayLink;

    @FindBy(css = "a[href*='activity']")
    private WebElement activityLink;

    @FindBy(css = "a[href*='openaccount']")
    private WebElement openAccountLink;

    public DashboardPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public String getWelcomeMessage() {
        return WaitUtils.untilVisible(driver, welcomeMessage, 10).getText();
    }

    public boolean isLoggedIn() {
        try {
            return WaitUtils.untilVisible(driver, welcomeMessage, 10).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void clickLogout() {
        WaitUtils.untilClickable(driver, logoutLink, 10).click();
    }

    public int getAccountCount() {
        WaitUtils.untilVisible(driver, accountsTable, 10);
        return accountRows.size();
    }

    public void navigateToTransfer() {
        WaitUtils.untilClickable(driver, transferLink, 10).click();
    }

    public void navigateToStatement() {
        WaitUtils.untilClickable(driver, activityLink, 10).click();
    }

    public void navigateToBillPay() {
        WaitUtils.untilClickable(driver, billPayLink, 10).click();
    }
    
    public String getFirstAccountId() {
        try {
            return accountRows.get(0).getText();
        } catch (Exception e) {
            return "";
        }
    }
}
