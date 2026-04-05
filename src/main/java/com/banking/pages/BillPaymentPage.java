package com.banking.pages;

import com.banking.utils.WaitUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class BillPaymentPage {
    private WebDriver driver;

    @FindBy(name = "payee.name")
    private WebElement payeeNameField;

    @FindBy(name = "payee.address.street")
    private WebElement addressField;

    @FindBy(name = "payee.address.city")
    private WebElement cityField;

    @FindBy(name = "payee.address.state")
    private WebElement stateField;

    @FindBy(name = "payee.address.zipCode")
    private WebElement zipCodeField;

    @FindBy(name = "payee.phoneNumber")
    private WebElement phoneField;

    @FindBy(name = "payee.accountNumber")
    private WebElement accountField;

    @FindBy(name = "verifyAccount")
    private WebElement verifyAccountField;

    @FindBy(name = "amount")
    private WebElement amountField;

    @FindBy(name = "fromAccountId")
    private WebElement fromAccountDropdown;

    @FindBy(css = "input[value='Send Payment']")
    private WebElement sendPaymentButton;

    @FindBy(css = "div#billpayResult h1")
    private WebElement successMessage;

    public BillPaymentPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void fillPayeeDetails(String name, String address, String city, String state, String zip, String phone) {
        WaitUtils.untilVisible(driver, payeeNameField, 10).sendKeys(name);
        WaitUtils.untilVisible(driver, addressField, 10).sendKeys(address);
        WaitUtils.untilVisible(driver, cityField, 10).sendKeys(city);
        WaitUtils.untilVisible(driver, stateField, 10).sendKeys(state);
        WaitUtils.untilVisible(driver, zipCodeField, 10).sendKeys(zip);
        WaitUtils.untilVisible(driver, phoneField, 10).sendKeys(phone);
    }

    public void fillPaymentDetails(String account, String verifyAccount, String amount, String fromAccountId) {
        WaitUtils.untilVisible(driver, accountField, 10).sendKeys(account);
        WaitUtils.untilVisible(driver, verifyAccountField, 10).sendKeys(verifyAccount);
        WaitUtils.untilVisible(driver, amountField, 10).sendKeys(amount);
        
        WaitUtils.sleep(1000); // Allow react/angular bindings to load
        try {
            new Select(WaitUtils.untilVisible(driver, fromAccountDropdown, 10)).selectByVisibleText(fromAccountId);
        } catch (Exception e) {}
    }

    public void clickSendPayment() {
        WaitUtils.untilClickable(driver, sendPaymentButton, 10).click();
    }

    public boolean isPaymentSuccessful() {
        try {
            return WaitUtils.untilVisible(driver, successMessage, 5).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getSuccessMessage() {
        try {
            return WaitUtils.untilVisible(driver, successMessage, 10).getText();
        } catch (Exception e) {
            return "";
        }
    }
}
