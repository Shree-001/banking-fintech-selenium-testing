package com.banking.utils;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ScreenshotUtils {

    public static String take(WebDriver driver, String testName) {
        if (driver == null) {
            return null;
        }
        
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
        String fileName = testName + "_" + timestamp + ".png";
        
        File directory = new File("screenshots");
        if (!directory.exists()) {
            directory.mkdirs();
        }
        
        File source = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        File target = new File(directory, fileName);
        
        try {
            FileUtils.copyFile(source, target);
        } catch (IOException e) {
            e.printStackTrace();
        }
        
        return target.getAbsolutePath();
    }
}
