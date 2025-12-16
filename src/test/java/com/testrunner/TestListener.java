package com.testrunner;

import com.utils.ScreenshotUtil;
import org.apache.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class TestListener implements ITestListener {
    private static final Logger logger = Logger.getLogger(TestListener.class);

    @Override
    public void onTestFailure(ITestResult result) {
        logger.error("❌ Test failed: " + result.getName());
        logger.error("🔍 Failure cause: " + result.getThrowable().getMessage());

        WebDriver driver = getWebDriverFromContext(result.getTestContext());
        if (driver != null) {
            ScreenshotUtil.captureScreenshot(driver, result.getName());
            logger.info("ℹ️ Current URL: " + driver.getCurrentUrl());
            logger.info("ℹ️ Page Title: " + driver.getTitle());
            logger.info("ℹ️ Page Source Snippet: " + driver.getPageSource().substring(0, Math.min(500, driver.getPageSource().length())));
        } else {
            logger.warn("⚠️ WebDriver not found in test context");
        }
    }

    private WebDriver getWebDriverFromContext(ITestContext context) {
        return (WebDriver) context.getAttribute("webDriver");
    }

    @Override
    public void onTestStart(ITestResult result) {
        logger.info("🚀 Starting test: " + result.getName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        logger.info("✅ Test passed: " + result.getName());
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        logger.warn("⚠️ Test skipped: " + result.getName());
    }

    @Override
    public void onStart(ITestContext context) {
        logger.info("🛠️ Test suite started: " + context.getName());
    }

    @Override
    public void onFinish(ITestContext context) {
        logger.info("🏁 Test suite finished: " + context.getName());
    }
}