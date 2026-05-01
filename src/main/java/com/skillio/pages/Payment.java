package com.skillio.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.remote.RemoteWebDriver;
import com.skillio.utils.WaitUtils;

public class Payment {

    private WaitUtils waitutil;

    // ── Locators ────────────────────────────────────────────────
    By proceedToCheckout = By.xpath("//a[normalize-space()='Proceed To Checkout']");
    By placeOrder        = By.xpath("//a[normalize-space()='Place Order']");
    By name              = By.xpath("//input[@name=\"name_on_card\"]");
    By cardNumber        = By.xpath("//input[@name=\"card_number\"]");
    By cvc               = By.xpath("//input[@name=\"cvc\"]");
    By expiryMonth       = By.xpath("//input[@name=\"expiry_month\"]");
    By expiryYear        = By.xpath("//input[@name=\"expiry_year\"]");
    By payButton         = By.id("submit");

    public Payment(RemoteWebDriver driver) {
        this.waitutil = new WaitUtils(driver);
    }

    /**
     * Complete the full checkout:
     *   Proceed → Place Order → fill payment form → Pay Now
     */
    public void payment() {
        waitutil.click(proceedToCheckout);
        waitutil.click(placeOrder);
        waitutil.sendKeys(name,        "John Doe");
        waitutil.sendKeys(cardNumber,  "4111111111111111");
        waitutil.sendKeys(cvc,         "123");
        waitutil.sendKeys(expiryMonth, "12");
        waitutil.sendKeys(expiryYear,  "2025");
        waitutil.click(payButton);
    }
}
