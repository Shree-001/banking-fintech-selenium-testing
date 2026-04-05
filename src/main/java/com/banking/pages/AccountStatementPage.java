package com.banking.pages;

import com.banking.utils.WaitUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

public class AccountStatementPage {
    private WebDriver driver;

    @FindBy(css = "select#accountId")
    private WebElement accountDropdown;

    @FindBy(css = "input#fromDate")
    private WebElement fromDateField;

    @FindBy(css = "input#toDate")
    private WebElement toDateField;

    @FindBy(css = "input#amount")
    private WebElement amountField;

    @FindBy(css = "select#transactionType")
    private WebElement transactionTypeDropdown;

    @FindBy(css = "input[value='Go']")
    private WebElement submitButton;

    @FindBy(css = "input[value='Reset']")
    private WebElement resetButton;

    @FindBy(css = "table#transactionTable")
    private WebElement statementTable;

    @FindBy(css = "table#transactionTable tbody tr")
    private List<WebElement> transactionRows;

    public AccountStatementPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void selectAccount(String accountId) {
        try {
            new Select(WaitUtils.untilVisible(driver, accountDropdown, 10)).selectByVisibleText(accountId);
        } catch (Exception e) {}
    }

    public void setDateRange(String from, String to) {
        WaitUtils.untilVisible(driver, fromDateField, 10).clear();
        fromDateField.sendKeys(from);
        WaitUtils.untilVisible(driver, toDateField, 10).clear();
        toDateField.sendKeys(to);
    }

    public void clickSubmit() {
        WaitUtils.untilClickable(driver, submitButton, 10).click();
    }

    public void clickReset() {
        try {
            WaitUtils.untilClickable(driver, resetButton, 5).click();
        } catch (Exception e) {
            // suppress if not found
        }
    }

    public int getTransactionCount() {
        try {
            WaitUtils.untilVisible(driver, statementTable, 5);
            return transactionRows.size();
        } catch (Exception e) {
            return 0;
        }
    }

    public void filterByAmount(String amount) {
        WaitUtils.untilVisible(driver, amountField, 10).clear();
        amountField.sendKeys(amount);
    }

    public void filterByType(String type) {
        try {
            new Select(WaitUtils.untilVisible(driver, transactionTypeDropdown, 10)).selectByVisibleText(type);
        } catch (Exception e) {}
    }
}
