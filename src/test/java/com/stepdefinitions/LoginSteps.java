package com.stepdefinitions;

import com.hooks.Hooks;
import com.pages.LoginPage;
import io.cucumber.java.en.*;
import org.apache.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class LoginSteps {

    private final WebDriver driver;
    private final LoginPage loginPage;
    private static final Logger logger = Logger.getLogger(LoginSteps.class);

    public LoginSteps() {
        this.driver = Hooks.getDriver();
        this.loginPage = new LoginPage(driver);
    }

    @Given("the user is on the BriBooks homepage")
    public void userIsOnTheBriBooksHomepage() {
        logger.info("Navigating to BriBooks homepage...");
        try {
            loginPage.navigateToHomePage("https://www.bribooks.com");
            loginPage.acceptCookiesIfPresent();
            logger.info("Homepage loaded and cookies accepted.");
        } catch (Exception e) {
            logger.error("Failed to load homepage or handle cookies: " + e.getMessage());
            Assert.fail("Could not load BriBooks homepage.");
        }
    }

    @When("the user clicks on the Login\\/Signup button")
    public void clickLoginButton() {
        logger.info("Clicking Login/Signup button...");
        try {
            loginPage.clickLoginButton();  // ✅ Aligned with LoginPage
            logger.info("Clicked Login/Signup button.");
        } catch (Exception e) {
            logger.error("Failed to click Login/Signup: " + e.getMessage());
            Assert.fail("Login button interaction failed.");
        }
    }

    @When("the user selects the {string} login option")
    public void selectLoginOption(String option) {
        logger.info("Selecting login option: " + option);
        try {
            loginPage.selectLoginOption(option);  // ✅ Aligned with LoginPage
            logger.info("Selected login option: " + option);
        } catch (Exception e) {
            logger.error("Failed to select login option: " + e.getMessage());
            Assert.fail("Login option not selectable.");
        }
    }

    @When("the user enters username {string} and password {string}")
    public void user_enters_username_and_password(String username, String password) {
        try {
            logger.info("Entering username...");
            loginPage.enterUsername(username);

            logger.info("Entering password...");
            loginPage.enterPassword(password);

            logger.info("Credentials entered.");
        } catch (Exception e) {
            logger.error("Error entering credentials: " + e.getMessage());
            Assert.fail("Failed to enter username or password.");
        }
    }

    @When("the user clicks on the Login button")
    public void clickLogin() {
        logger.info("Clicking Login button...");
        try {
            if (loginPage.isErrorDisplayed()) {
                logger.warn("CAPTCHA detected! Awaiting manual resolution...");
                loginPage.waitForManualCaptchaBypass();  // Wait for manual action
            }

            loginPage.clickLoginButton();  // ✅ Aligned with LoginPage
            logger.info("Clicked Login button.");
        } catch (Exception e) {
            logger.error("Login click failed: " + e.getMessage());
            Assert.fail("Login button click issue.");
        }
    }

    @When("the user closes the login popup if it is displayed")
    public void closePopupIfVisible() {
        logger.info("Checking for login popup...");
        try {
            loginPage.closeLoginPopupIfVisible();  // ✅ Aligned with LoginPage
            logger.info("Login popup closed if visible.");
        } catch (Exception e) {
            logger.warn("Could not close popup or not visible: " + e.getMessage());
        }
    }

    @Then("the user should be navigated to the dashboard")
    public void theUserShouldBeNavigatedToDashboard() {
        logger.info("Verifying dashboard...");
        try {
            Assert.assertTrue(loginPage.isDashboardVisible(), "Dashboard is not visible!");
            logger.info("Dashboard successfully verified.");
        } catch (Exception e) {
            logger.error("Dashboard check failed: " + e.getMessage());
            Assert.fail("Dashboard not detected.");
        }
    }

    @Then("an error message should be displayed")
    public void anErrorMessageShouldBeDisplayed() {
        logger.info("Verifying error message...");
        try {
            Assert.assertTrue(loginPage.isErrorDisplayed(), "Error message not displayed!");
            logger.info("Error message displayed.");
        } catch (Exception e) {
            logger.error("Error message check failed: " + e.getMessage());
            Assert.fail("Login error message not shown.");
        }
    }
}
