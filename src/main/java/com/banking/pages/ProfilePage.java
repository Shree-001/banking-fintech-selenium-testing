package com.banking.pages;

import com.banking.utils.WaitUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProfilePage {
    private WebDriver driver;

    @FindBy(id = "customer.firstName")
    private WebElement firstNameField;

    @FindBy(id = "customer.lastName")
    private WebElement lastNameField;

    @FindBy(id = "customer.address.street")
    private WebElement addressField;

    @FindBy(id = "customer.address.city")
    private WebElement cityField;

    @FindBy(id = "customer.address.state")
    private WebElement stateField;

    @FindBy(id = "customer.address.zipCode")
    private WebElement zipCodeField;

    @FindBy(id = "customer.phoneNumber")
    private WebElement phoneField;

    @FindBy(css = "input[value='Update Profile']")
    private WebElement updateButton;

    @FindBy(css = "p.title")
    private WebElement successMessage;

    public ProfilePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void updateProfile(String firstName, String lastName) {
        WaitUtils.untilVisible(driver, firstNameField, 10).clear();
        firstNameField.sendKeys(firstName);

        WaitUtils.untilVisible(driver, lastNameField, 10).clear();
        lastNameField.sendKeys(lastName);
        
        WaitUtils.untilClickable(driver, updateButton, 10).click();
    }

    public String getSuccessMessage() {
        try {
            return WaitUtils.untilVisible(driver, successMessage, 10).getText();
        } catch (Exception e) {
            return "";
        }
    }

    public boolean isUpdateSuccessful() {
        try {
            return WaitUtils.untilVisible(driver, successMessage, 5).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
