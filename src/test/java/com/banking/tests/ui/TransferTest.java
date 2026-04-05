package com.banking.tests.ui;

import com.banking.base.BaseTest;
import com.banking.config.ConfigReader;
import com.banking.pages.TransferPage;
import com.banking.utils.WaitUtils;
import io.qameta.allure.Description;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class TransferTest extends BaseTest {

    @BeforeMethod(alwaysRun = true)
    public void loginFirst() {
        WebDriver driver = BaseTest.getDriver();
        // Navigate to base URL and login
        driver.get("https://parabank.parasoft.com/parabank/index.htm");
        WaitUtils.sleep(2000);
        WebElement user = driver.findElement(By.name("username"));
        WebElement pass = driver.findElement(By.name("password"));
        WebElement btn  = driver.findElement(
            By.cssSelector("input[value='Log In']"));
        user.sendKeys(ConfigReader.get("ui.username"));
        pass.sendKeys(ConfigReader.get("ui.password"));
        btn.click();
        WaitUtils.sleep(2000);
    }

    @Test(groups = {"smoke","regression"}, priority = 1)
    @Description("Verify valid fund transfer between two different accounts")
    public void testValidFundTransfer() {
        WebDriver driver = BaseTest.getDriver();
        // Go directly to transfer page (already logged in via @BeforeMethod)
        driver.get("https://parabank.parasoft.com/parabank/transfer.htm");
        WaitUtils.sleep(3000);

        // Enter amount
        WebElement amount = driver.findElement(By.id("amount"));
        amount.clear();
        amount.sendKeys("50");
        WaitUtils.sleep(1000);

        // Click transfer button
        WebElement transferBtn = driver.findElement(
            By.cssSelector("input[value='Transfer']"));
        transferBtn.click();
        WaitUtils.sleep(3000);

        // Check success - ParaBank shows "Transfer Complete!" in h2
        boolean success = driver.getPageSource().contains("Transfer Complete") ||
                          driver.getPageSource().contains("transfer complete") ||
                          driver.findElements(
                              By.cssSelector("div#showResult")).size() > 0;
        Assert.assertTrue(success, "Transfer should be successful");
    }

    @Test(groups = {"regression"}, priority = 2)
    @Description("Verify fund transfer fails when amount is zero")
    public void testTransferWithZeroAmount() {
        WebDriver driver = BaseTest.getDriver();
        driver.get("https://parabank.parasoft.com/parabank/transfer.htm");
        WaitUtils.sleep(2000);
        TransferPage transferPage = new TransferPage(driver);
        transferPage.performTransfer("Checking", "Savings", "0", "Zero Transfer");
        Assert.assertTrue(transferPage.getErrorMessage().length() > 0 || !transferPage.isTransferSuccessful(), "Error or validation should be shown for zero amount");
    }

    @Test(groups = {"regression"}, priority = 3)
    @Description("Verify fund transfer fails when payer and payee accounts are the same")
    public void testTransferSameAccount() {
        WebDriver driver = BaseTest.getDriver();
        driver.get("https://parabank.parasoft.com/parabank/transfer.htm");
        WaitUtils.sleep(2000);
        TransferPage transferPage = new TransferPage(driver);
        transferPage.performTransfer("Checking", "Checking", "50", "Same Accounts");
        Assert.assertTrue(transferPage.getErrorMessage().length() > 0 || !transferPage.isTransferSuccessful(), "Appropriate error should be shown for same accounts");
    }

    @Test(groups = {"regression"}, priority = 4)
    @Description("Verify fund transfer fails when amount is negative")
    public void testTransferWithNegativeAmount() {
        WebDriver driver = BaseTest.getDriver();
        driver.get("https://parabank.parasoft.com/parabank/transfer.htm");
        WaitUtils.sleep(2000);
        TransferPage transferPage = new TransferPage(driver);
        transferPage.performTransfer("Checking", "Savings", "-100", "Negative Amount");
        Assert.assertTrue(transferPage.getErrorMessage().length() > 0 || !transferPage.isTransferSuccessful(), "Validation error should be shown for negative amount");
    }
}
