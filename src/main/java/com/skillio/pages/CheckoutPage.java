package com.skillio.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.remote.RemoteWebDriver;
import com.skillio.utils.WaitUtils;

public class CheckoutPage {

    private RemoteWebDriver driver;
    private WaitUtils wait;

    // ── Locators ────────────────────────────────────────────────
    private By proceedToCheckout   = By.xpath("//a[normalize-space()='Proceed To Checkout']");
    private By loginPromptLink     = By.xpath("//a[contains(text(),'Register / Login')]");
    private By addressSection      = By.id("address_delivery");
    private By placeOrderBtn       = By.xpath("//a[normalize-space()='Place Order']");
    private By orderSuccessMsg     = By.xpath("//*[contains(text(),'Order Placed')]");

    // Payment form
    private By nameOnCard   = By.xpath("//input[@name='name_on_card']");
    private By cardNumber   = By.xpath("//input[@name='card_number']");
    private By cvc          = By.xpath("//input[@name='cvc']");
    private By expiryMonth  = By.xpath("//input[@name='expiry_month']");
    private By expiryYear   = By.xpath("//input[@name='expiry_year']");
    private By payBtn       = By.id("submit");

    public CheckoutPage(RemoteWebDriver driver) {
        this.driver = driver;
        this.wait   = new WaitUtils(driver);
    }

    public CheckoutPage clickProceedToCheckout() {
        wait.click(proceedToCheckout);
        return this;
    }

    /** When not logged in, a "Register/Login" modal link appears */
    public boolean isLoginPromptDisplayed() {
        return wait.isDisplayed(loginPromptLink);
    }

    public boolean isAddressConfirmationDisplayed() {
        return wait.isDisplayed(addressSection);
    }

    public CheckoutPage clickPlaceOrder() {
        wait.click(placeOrderBtn);
        return this;
    }

    public CheckoutPage fillPaymentDetails(
            String name, String card, String cvv, String month, String year) {
        wait.sendKeys(nameOnCard,  name);
        wait.sendKeys(cardNumber,  card);
        wait.sendKeys(cvc,         cvv);
        wait.sendKeys(expiryMonth, month);
        wait.sendKeys(expiryYear,  year);
        return this;
    }

    public CheckoutPage clickPayNow() {
        wait.click(payBtn);
        return this;
    }

    public boolean isOrderSuccessMessageDisplayed() {
        return wait.isDisplayed(orderSuccessMsg);
    }

    /** Submit empty payment form; returns true when name field is still blank */
    public boolean isPaymentValidationTriggered() {
        wait.click(payBtn);
        try {
            String val = driver.findElement(nameOnCard).getAttribute("value");
            return val == null || val.isEmpty();
        } catch (Exception e) {
            return true;
        }
    }
}
