package com.pages;

import org.apache.log4j.Logger;
import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;
import java.util.Set;

public class LoginPage {

    private WebDriver driver;
    private WebDriverWait wait;
    private static final Logger logger = Logger.getLogger(LoginPage.class);

    // ===========================
    // Locators
    // ===========================

    @FindBy(xpath = "//button[text()='Accept All Cookies']")
    private WebElement acceptCookiesButton;

    @FindBy(xpath = "/html[1]/body[1]/div[1]/div[1]/header[1]/nav[1]/div[1]/div[2]/div[1]/a[1]")
    private WebElement loginSignupButton;

    @FindBy(xpath = "//div[@role='button' and contains(.,'USERNAME')]")
    private WebElement usernameLoginOption;

    @FindBy(xpath = "//input[@placeholder='Username']")
    private WebElement usernameInput;

    @FindBy(xpath = "//input[@placeholder='Password']")
    private WebElement passwordInput;

    @FindBy(xpath = "//button[contains(@class, 'login') or contains(text(), 'Login')]")
    private WebElement loginButton;

    @FindBy(xpath = "//div[contains(@class, 'dashboard') or contains(text(),'My Dashboard')]")
    private WebElement dashboardSection;

    @FindBy(xpath = "//div[contains(@class,'alert') or contains(text(),'Invalid') or contains(text(),'required')]")
    private WebElement errorMessage;

    @FindBy(xpath = "//div[contains(@class, 'captcha')] | //iframe[contains(@src, 'captcha')]")
    private WebElement captchaFrame;

    @FindBy(xpath = "//button[contains(@class,'close')]")
    private WebElement closePopupButton;

    // ===========================
    // Constructor
    // ===========================

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        PageFactory.initElements(driver, this);
    }

    // ===========================
    // Page Methods
    // ===========================

    public void navigateToHomePage(String url) {
        try {
            driver.get(url);
            logger.info("Navigated to homepage: " + url);
        } catch (Exception e) {
            logger.error("Failed to navigate to homepage: " + e.getMessage());
            throw e;
        }
    }

    public void acceptCookiesIfPresent() {
        try {
            wait.withTimeout(Duration.ofSeconds(5));
            if (acceptCookiesButton.isDisplayed()) {
                acceptCookiesButton.click();
                logger.info("Accepted cookies.");
            }
        } catch (Exception e) {
            logger.warn("Cookies not present or already accepted.");
        } finally {
            wait.withTimeout(Duration.ofSeconds(15)); // reset
        }
    }

    public void clickLoginButton() {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(loginSignupButton));
            loginSignupButton.click();
            logger.info("Clicked Login/Signup button.");
        } catch (Exception e) {
            logger.error("Login button not clickable: " + e.getMessage());
            throw e;
        }
    }

    public void selectLoginOption(String option) {
        try {
            if (option.equalsIgnoreCase("Username")) {
                wait.until(ExpectedConditions.elementToBeClickable(usernameLoginOption)).click();
                logger.info("Clicked on Username tab.");
                
                // Wait for username input field to appear
                wait.until(ExpectedConditions.visibilityOf(usernameInput));
                logger.info("Username input is visible.");
            }
        } catch (Exception e) {
            logger.error("Username login option not clickable or visible: " + e.getMessage());
            throw new AssertionError("Login option not selectable.", e);
        }
    }
    public void switchToLoginWindowIfOpened() {
        String currentWindow = driver.getWindowHandle();
        Set<String> allWindows = driver.getWindowHandles();

        if (allWindows.size() > 1) {
            for (String win : allWindows) {
                if (!win.equals(currentWindow)) {
                    driver.switchTo().window(win);
                    logger.info("🔄 Switched to login window/tab.");
                    break;
                }
            }
        }
    }

    public void enterUsername(String username) {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(usernameInput));
            usernameInput.clear();
            usernameInput.sendKeys(username);
            logger.info("Entered username: " + username);
        } catch (TimeoutException te) {
            logger.error("Timeout: Username input field not clickable - " + te.getMessage(), te);
            throw te;
        } catch (Exception e) {
            logger.error("Error entering username: " + e.getMessage(), e);
            throw e;
        }
    }



    public void enterPassword(String password) {
        try {
            wait.until(ExpectedConditions.visibilityOf(passwordInput));
            passwordInput.clear();
            passwordInput.sendKeys(password);
            logger.info("Entered password.");
        } catch (Exception e) {
            logger.error("Password field not interactable: " + e.getMessage());
            throw e;
        }
    }
    public void clickLoginSubmitButton() {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(loginButton));
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", loginButton);
            logger.info("Clicked login button using JavaScript.");
        } catch (Exception e) {
            logger.error("Error clicking login button: " + e.getMessage(), e);
            throw e;
        }
    }

    public void handleWindowSwitchAfterLogin() {
        try {
            String originalWindow = driver.getWindowHandle();
            Set<String> allWindows = driver.getWindowHandles();

            // Wait for a new window if any
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(driver -> driver.getWindowHandles().size() > 1);

            allWindows = driver.getWindowHandles();  // Refresh the set
            for (String window : allWindows) {
                if (!window.equals(originalWindow)) {
                    driver.switchTo().window(window);
                    logger.info("🔄 Switched to new window for CAPTCHA/phone verification.");
                    break;
                }
            }

        } catch (Exception e) {
            logger.error("❌ Error handling window switch after login: " + e.getMessage(), e);
            throw e;
        }
    }


    public boolean isCaptchaDisplayed() {
        try {
            driver.switchTo().defaultContent();
            return captchaFrame.isDisplayed();
        } catch (NoSuchElementException | TimeoutException e) {
            return false;
        }
    }

    public void waitForManualCaptchaBypass() {
        logger.warn("Manual CAPTCHA resolution required...");
        try {
            Thread.sleep(20000); // 20 seconds wait for manual CAPTCHA
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public void closeLoginPopupIfVisible() {
        try {
            if (closePopupButton.isDisplayed()) {
                closePopupButton.click();
                logger.info("Closed login popup.");
            }
        } catch (Exception e) {
            logger.warn("Login popup not visible or already closed.");
        }
    }

    public boolean isDashboardVisible() {
        try {
            return dashboardSection.isDisplayed();
        } catch (Exception e) {
            logger.warn("Dashboard not found: " + e.getMessage());
            return false;
        }
    }

    public boolean isErrorDisplayed() {
        try {
            return errorMessage.isDisplayed();
        } catch (Exception e) {
            logger.warn("Error message not visible.");
            return false;
        }
    }
    
}
