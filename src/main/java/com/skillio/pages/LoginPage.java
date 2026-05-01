package com.skillio.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.remote.RemoteWebDriver;
import com.skillio.utils.WaitUtils;

public class LoginPage {

    private RemoteWebDriver driver;
    private WaitUtils wait;

    // ── Locators ────────────────────────────────────────────────
    private By signin      = By.cssSelector("i.fa-lock");
    private By email       = By.cssSelector(".login-form input[type='email']");
    private By password    = By.cssSelector(".login-form input[type='password']");
    private By submit      = By.cssSelector(".login-form button[type='submit']");
    private By logoutBtn   = By.xpath("//a[normalize-space()='Logout']");
    private By errorMsg    = By.xpath(
        "//*[contains(text(),'incorrect') or contains(text(),'Invalid') or contains(text(),'wrong')]");

    public LoginPage(RemoteWebDriver driver) {
        this.driver = driver;
        this.wait   = new WaitUtils(driver);
    }

    // ── Actions ─────────────────────────────────────────────────

    public LoginPage clickSignIn() {
        wait.click(signin);
        return this;
    }

    public LoginPage enterEmail(String emailId) {
        wait.sendKeys(email, emailId);
        return this;
    }

    public LoginPage enterPassword(String pass) {
        wait.sendKeys(password, pass);
        return this;
    }

    public LoginPage clickSubmit() {
        wait.click(submit);
        return this;
    }

    /** Full login in one call */
    public LoginPage login(String emailId, String pass) {
        clickSignIn();
        enterEmail(emailId);
        enterPassword(pass);
        clickSubmit();
        return this;
    }

    // ── Verifications ────────────────────────────────────────────

    public boolean isLoginSuccessful() {
        return wait.isDisplayed(logoutBtn);
    }

    public boolean isErrorDisplayed() {
        return wait.isDisplayed(errorMsg);
    }

    /**
     * Returns the browser's HTML5 validation tooltip for the email field.
     * Non-empty = validation fired (e.g. "Please fill in this field" or
     * "Please enter an email address" for abc.com format).
     */
    public String getEmailValidationMessage() {
        return driver.findElement(email).getAttribute("validationMessage");
    }

    public String getPasswordValidationMessage() {
        return driver.findElement(password).getAttribute("validationMessage");
    }
}
