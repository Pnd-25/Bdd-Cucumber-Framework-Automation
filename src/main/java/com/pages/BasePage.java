package com.pages;

import org.apache.log4j.Logger;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BasePage {

    protected WebDriver driver;
    protected WebDriverWait wait;
    protected Logger logger = Logger.getLogger(BasePage.class);

    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public void click(WebElement element) {
        wait.until(ExpectedConditions.elementToBeClickable(element)).click();
    }

    public void type(WebElement element, String text) {
        wait.until(ExpectedConditions.visibilityOf(element)).clear();
        element.sendKeys(text);
    }

    public boolean isElementVisible(WebElement element) {
        try {
            wait.until(ExpectedConditions.visibilityOf(element));
            return element.isDisplayed();
        } catch (NoSuchElementException | TimeoutException e) {
            return false;
        }
    }

    // ✅ NEW: Handle cookie popup if it appears
    public void acceptCookiesIfPresent() {
        try {
            WebElement acceptAllCookiesBtn = driver.findElement(By.xpath("//button[contains(text(), 'Accept All Cookies')]"));
            if (acceptAllCookiesBtn.isDisplayed()) {
                acceptAllCookiesBtn.click();
                logger.info("Accepted cookies");
            }
        } catch (NoSuchElementException e) {
            logger.info("Cookies popup not found, continuing...");
        }
    }
}
