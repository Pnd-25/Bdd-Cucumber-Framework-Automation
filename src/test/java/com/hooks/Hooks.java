package com.hooks;

import com.utils.ConfigReader;
import com.utils.DriverManager;
import com.utils.ScreenshotUtil;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import org.apache.log4j.Logger;
import org.openqa.selenium.WebDriver;

public class Hooks {

    private static final Logger logger = Logger.getLogger(Hooks.class);
    private static WebDriver driver;

    @Before
    public void setup() {
        if (driver == null) {
            driver = DriverManager.getDriver();
            String url = ConfigReader.getProperty("url");
            driver.get(url);
            driver.manage().window().maximize();
            logger.info("🚀 Browser launched and navigated to: " + url);
        }
    }

    @After
    public void tearDown(io.cucumber.java.Scenario scenario) {
        if (driver != null) {
            try {
                if (scenario.isFailed()) {
                    System.out.println("❌ Scenario failed: " + scenario.getName());
                    ScreenshotUtil.captureScreenshot(driver, scenario.getName()); // 💥 Call added here
                }
                DriverManager.quit();
                logger.info("🧹 Browser closed.");
            } catch (Exception e) {
                logger.error("Failed to close browser: " + e.getMessage());
            } finally {
                driver = null;
            }
        }
    }

    public static WebDriver getDriver() {
        return driver;
    }
}
