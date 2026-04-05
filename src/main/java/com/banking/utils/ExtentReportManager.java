package com.banking.utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import java.io.File;

public class ExtentReportManager {
    private static ExtentReports extent;
    private static ThreadLocal<ExtentTest> extentTest = new ThreadLocal<>();

    public static void initReport() {
        if (extent == null) {
            File reportDir = new File("reports");
            if (!reportDir.exists()) {
                reportDir.mkdirs();
            }
            ExtentSparkReporter spark = new ExtentSparkReporter("reports/Banking_FinTech_Automation_Report.html");
            spark.config().setDocumentTitle("Automation Report");
            spark.config().setReportName("Banking FinTech Test Report");
            spark.config().setTheme(Theme.STANDARD);

            extent = new ExtentReports();
            extent.attachReporter(spark);
            extent.setSystemInfo("Project", "Banking FinTech");
            extent.setSystemInfo("SDET", "Shree-001");
        }
    }

    public static void createTest(String name, String description) {
        if (extent == null) {
            initReport();
        }
        ExtentTest test = extent.createTest(name, description);
        extentTest.set(test);
    }

    public static ExtentTest getTest() {
        return extentTest.get();
    }

    public static void pass(String message) {
        if (getTest() != null) {
            getTest().pass(message);
        }
    }

    public static void fail(String message) {
        if (getTest() != null) {
            getTest().fail(message);
        }
    }

    public static void skip(String message) {
        if (getTest() != null) {
            getTest().skip(message);
        }
    }

    public static void flushReport() {
        if (extent != null) {
            extent.flush();
        }
    }
}
