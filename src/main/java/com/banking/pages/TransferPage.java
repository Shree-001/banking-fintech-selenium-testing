package com.banking.pages;

import com.banking.utils.WaitUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.StaleElementReferenceException;

public class TransferPage {
    private WebDriver driver;

    @FindBy(css = "select#fromAccountId")
    private WebElement payerAccountDropdown;

    @FindBy(css = "select#toAccountId")
    private WebElement payeeAccountDropdown;

    @FindBy(css = "input#amount")
    private WebElement amountField;

    @FindBy(css = "input[value='Transfer']")
    private WebElement transferButton;

    @FindBy(css = "div#showResult h2")
    private WebElement successMessage;

    @FindBy(css = "p.error") 
    private WebElement errorMessage;

    public TransferPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void selectPayerAccount(String accountId) {
        try {
            new Select(WaitUtils.untilVisible(driver, payerAccountDropdown, 10)).selectByVisibleText(accountId);
        } catch (Exception e) {}
    }

    public void selectPayeeAccount(String accountId) {
        try {
            new Select(WaitUtils.untilVisible(driver, payeeAccountDropdown, 10)).selectByVisibleText(accountId);
        } catch (Exception e) {}
    }

    public void enterAmount(String amount) {
        WaitUtils.untilVisible(driver, amountField, 10).sendKeys(amount);
    }

    public void enterDescription(String desc) {
        // Not implemented in ParaBank
    }

    public void clickTransfer() {
        WaitUtils.untilClickable(driver, transferButton, 10).click();
        WaitUtils.sleep(1000);
    }

    public String getSuccessMessage() {
        try {
            return WaitUtils.untilVisible(driver, successMessage, 10).getText();
        } catch (StaleElementReferenceException e) {
            return successMessage.getText();
        } catch (Exception e) {
            return "";
        }
    }

    public boolean isTransferSuccessful() {
        try {
            return WaitUtils.untilVisible(driver, successMessage, 5).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getErrorMessage() {
        try {
            return WaitUtils.untilVisible(driver, errorMessage, 5).getText();
        } catch (Exception e) {
            return "";
        }
    }

    public void performTransfer(String payer, String payee, String amount, String desc) {
        WaitUtils.sleep(1000); // Allow angular bindings to load
        if (payer != null && !payer.isEmpty()) selectPayerAccount(payer);
        if (payee != null && !payee.isEmpty()) selectPayeeAccount(payee);
        if (amount != null) enterAmount(amount);
        if (desc != null) enterDescription(desc);
        clickTransfer();
    }
}
