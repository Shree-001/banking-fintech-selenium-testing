package com.banking.utils;

import com.banking.config.ConfigReader;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class WaitUtils {

    private static Duration getExplicitWait() {
        return Duration.ofSeconds(ConfigReader.getInt("explicit.wait"));
    }

    public static WebElement untilVisible(WebDriver driver, WebElement el, int seconds) {
        WebDriverWait wait = new WebDriverWait(driver, getExplicitWait());
        return wait.until(ExpectedConditions.visibilityOf(el));
    }

    public static WebElement untilClickable(WebDriver driver, WebElement el, int seconds) {
        WebDriverWait wait = new WebDriverWait(driver, getExplicitWait());
        return wait.until(ExpectedConditions.elementToBeClickable(el));
    }

    public static boolean untilTextPresent(WebDriver driver, WebElement el, String text, int seconds) {
        WebDriverWait wait = new WebDriverWait(driver, getExplicitWait());
        return wait.until(ExpectedConditions.textToBePresentInElement(el, text));
    }

    public static boolean untilInvisible(WebDriver driver, WebElement el, int seconds) {
        WebDriverWait wait = new WebDriverWait(driver, getExplicitWait());
        return wait.until(ExpectedConditions.invisibilityOf(el));
    }

    public static boolean untilUrlContains(WebDriver driver, String partialUrl, int seconds) {
        WebDriverWait wait = new WebDriverWait(driver, getExplicitWait());
        return wait.until(ExpectedConditions.urlContains(partialUrl));
    }

    public static WebElement untilPresent(WebDriver driver, By locator, int seconds) {
        WebDriverWait wait = new WebDriverWait(driver, getExplicitWait());
        return wait.until(ExpectedConditions.presenceOfElementLocated(locator));
    }

    public static void sleep(int milliseconds) {
        try {
            Thread.sleep(milliseconds);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
