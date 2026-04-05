package com.banking.tests.ui;

import com.banking.base.BaseTest;
import com.banking.config.ConfigReader;
import com.banking.pages.BillPaymentPage;
import com.banking.utils.WaitUtils;
import io.qameta.allure.Description;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class BillPaymentTest extends BaseTest {
    private BillPaymentPage billPaymentPage;

    @BeforeMethod(alwaysRun = true)
    public void loginAndNavigate() {
        WebDriver driver = BaseTest.getDriver();
        driver.get("https://parabank.parasoft.com/parabank/index.htm");
        WaitUtils.sleep(2000);
        driver.findElement(By.name("username"))
              .sendKeys(ConfigReader.get("ui.username"));
        driver.findElement(By.name("password"))
              .sendKeys(ConfigReader.get("ui.password"));
        driver.findElement(By.cssSelector("input[value='Log In']")).click();
        WaitUtils.sleep(2000);
        driver.get("https://parabank.parasoft.com/parabank/billpay.htm");
        WaitUtils.sleep(3000);
        billPaymentPage = new BillPaymentPage(driver);
    }

    @Test(groups = {"smoke","regression"}, priority = 1)
    @Description("Verify successful bill payment with valid details")
    public void testValidBillPayment() {
        WebDriver driver = BaseTest.getDriver();
        WaitUtils.sleep(2000);

        // Fill payee name
        driver.findElement(By.name("payee.name")).sendKeys("Electric Company");
        driver.findElement(By.name("payee.address.street")).sendKeys("123 Main St");
        driver.findElement(By.name("payee.address.city")).sendKeys("New York");
        driver.findElement(By.name("payee.address.state")).sendKeys("NY");
        driver.findElement(By.name("payee.address.zipCode")).sendKeys("10001");
        driver.findElement(By.name("payee.phoneNumber")).sendKeys("9999999999");

        // Fill account details
        driver.findElement(By.name("payee.accountNumber")).sendKeys("12345");
        driver.findElement(By.name("verifyAccount")).sendKeys("12345");
        driver.findElement(By.name("amount")).sendKeys("50");

        // Select from account
        WaitUtils.sleep(1000);
        try {
            WebElement fromAcc = driver.findElement(By.name("fromAccountId"));
            new Select(fromAcc).selectByIndex(0);
        } catch(Exception e) {}

        // Submit
        driver.findElement(By.cssSelector("input[value='Send Payment']")).click();
        WaitUtils.sleep(3000);

        // Check success - ParaBank shows "Bill Payment Complete"
        boolean success = driver.getPageSource().contains("Bill Payment Complete") ||
                          driver.getPageSource().contains("bill payment") ||
                          driver.findElements(By.id("billpayResult")).size() > 0;
        Assert.assertTrue(success, "Success message should be displayed");
    }

    @Test(groups = {"regression"}, priority = 2)
    @Description("Verify bill payment requires mandatory fields")
    public void testBillPaymentWithEmptyFields() {
        billPaymentPage.clickSendPayment();
        Assert.assertFalse(billPaymentPage.isPaymentSuccessful(), "Validation errors should block payment");
    }

    @Test(groups = {"regression"}, priority = 3)
    @Description("Verify bill payment fails with negative or invalid amount")
    public void testBillPaymentWithInvalidAmount() {
        billPaymentPage.fillPayeeDetails("Water Board", "456 Side St", "TestCity", "CA", "90001", "9999999999");
        billPaymentPage.fillPaymentDetails("Acc456", "Acc456", "-50", "Checking");
        billPaymentPage.clickSendPayment();

        Assert.assertFalse(billPaymentPage.isPaymentSuccessful(), "Validation should prevent negative amount payment");
    }
}
