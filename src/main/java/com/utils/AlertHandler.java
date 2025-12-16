package com.utils;

import org.apache.log4j.Logger;
import org.openqa.selenium.Alert;
import org.openqa.selenium.NoAlertPresentException;
import org.openqa.selenium.WebDriver;

public class AlertHandler {
    private static final Logger logger = Logger.getLogger(AlertHandler.class);

    public static void handleAlertIfPresent(WebDriver driver) {
        try {
            Alert alert = driver.switchTo().alert();
            logger.info("Alert detected with message: " + alert.getText());
            alert.accept();
            logger.info("Alert accepted.");
        } catch (NoAlertPresentException e) {
            logger.info("No alert present.");
        }
    }
}
