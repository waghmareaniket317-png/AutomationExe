package com.skillio.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.remote.RemoteWebDriver;
import com.skillio.utils.WaitUtils;

public class ContactPage {

    private RemoteWebDriver driver;
    private WaitUtils wait;

    // ── Locators ────────────────────────────────────────────────
    private By contactNav   = By.xpath("//a[@href='/contact_us']");
    private By nameField    = By.xpath("//input[@name='name']");
    private By emailField   = By.xpath("//input[@name='email']");
    private By subjectField = By.xpath("//input[@name='subject']");
    private By messageArea  = By.id("message");
    private By uploadField  = By.xpath("//input[@name='upload_file']");
    private By submitBtn    = By.xpath("//input[@name='submit']");
    private By successMsg   = By.xpath("//*[contains(text(),'Success')]");

    public ContactPage(RemoteWebDriver driver) {
        this.driver = driver;
        this.wait   = new WaitUtils(driver);
    }

    public ContactPage navigateToContact() {
        wait.click(contactNav);
        return this;
    }

    public ContactPage fillContactForm(
            String name, String email, String subject, String message) {
        wait.sendKeys(nameField,    name);
        wait.sendKeys(emailField,   email);
        wait.sendKeys(subjectField, subject);
        wait.sendKeys(messageArea,  message);
        return this;
    }

    public ContactPage uploadFile(String filePath) {
        driver.findElement(uploadField).sendKeys(filePath);
        return this;
    }

    public ContactPage submit() {
        wait.click(submitBtn);
        // The site shows a browser confirm dialog on submit
        try { driver.switchTo().alert().accept(); } catch (Exception ignored) {}
        return this;
    }

    public boolean isSuccessMessageDisplayed() {
        return wait.isDisplayed(successMsg);
    }

    public String getNameValidationMessage() {
        return driver.findElement(nameField).getAttribute("validationMessage");
    }

    public String getEmailValidationMessage() {
        return driver.findElement(emailField).getAttribute("validationMessage");
    }
}
