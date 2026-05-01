package com.skillio.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.remote.RemoteWebDriver;
import com.skillio.utils.WaitUtils;

public class RegistrationPage {

    private RemoteWebDriver driver;
    private WaitUtils wait;

    // ── Signup form (step 1) ─────────────────────────────────────
    private By signupName  = By.cssSelector(".signup-form input[type='text']");
    private By signupEmail = By.cssSelector(".signup-form input[type='email']");
    private By signupBtn   = By.cssSelector(".signup-form button[type='submit']");

    // ── Account info form (step 2) ───────────────────────────────
    private By genderMr       = By.id("id_gender1");
    private By passwordField  = By.id("password");
    private By firstName      = By.id("first_name");
    private By lastName       = By.id("last_name");
    private By address        = By.id("address1");
    private By state          = By.id("state");
    private By city           = By.id("city");
    private By zipcode        = By.id("zipcode");
    private By mobileNumber   = By.id("mobile_number");
    private By createAccBtn   = By.cssSelector("button[data-qa='create-account']");

    // ── Confirmation ─────────────────────────────────────────────
    private By accountCreated = By.xpath("//*[contains(text(),'Account Created')]");
    private By emailExists    = By.xpath("//*[contains(text(),'already exist')]");

    public RegistrationPage(RemoteWebDriver driver) {
        this.driver = driver;
        this.wait   = new WaitUtils(driver);
    }

    /** Full registration flow */
    public RegistrationPage register(String name, String email, String pass) {
        // Step 1 – signup form
        wait.click(By.cssSelector("i.fa-lock"));          // open login/signup page
        wait.sendKeys(signupName, name);
        wait.sendKeys(signupEmail, email);
        wait.click(signupBtn);

        // Step 2 – account info
        wait.click(genderMr);
        wait.sendKeys(passwordField, pass);

        // DOB via JS (selects are pre-populated; we set known indices)
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript(
            "document.getElementById('days').selectedIndex=1;" +
            "document.getElementById('months').selectedIndex=1;" +
            "document.getElementById('years').selectedIndex=5;"
        );

        wait.sendKeys(firstName, "Test");
        wait.sendKeys(lastName,  "User");
        wait.sendKeys(address,   "123 Test Street");

        // Country dropdown
        js.executeScript("document.getElementById('country').value='India';");

        wait.sendKeys(state,        "Maharashtra");
        wait.sendKeys(city,         "Aurangabad");
        wait.sendKeys(zipcode,      "431001");
        wait.sendKeys(mobileNumber, "9876543210");
        wait.click(createAccBtn);
        return this;
    }

    public boolean isAccountCreated() {
        return wait.isDisplayed(accountCreated);
    }

    public boolean isEmailAlreadyExistsErrorDisplayed() {
        return wait.isDisplayed(emailExists);
    }
}
