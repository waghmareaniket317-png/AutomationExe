package com.skillio.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.remote.RemoteWebDriver;
import com.skillio.utils.WaitUtils;

public class AddToCart {

    private RemoteWebDriver driver;
    private WaitUtils waitutil;

    // ── Locators ────────────────────────────────────────────────
    By viewproduct  = By.xpath("//a[normalize-space()='View Product']");
    By quantityInput= By.id("quantity");
    By addtocart    = By.xpath("//button[@class=\"btn btn-default cart\"]");
    By viewcart     = By.xpath("//u[text()='View Cart']");

    public AddToCart(RemoteWebDriver driver) {
        this.driver   = driver;
        this.waitutil = new WaitUtils(driver);
    }

    /**
     * From the Men → Tshirts category listing:
     *   1. Scroll down so products are visible
     *   2. Click "View Product" on the first result
     *   3. Set quantity to 2
     *   4. Add to cart → View Cart
     */
    public void addtocartpage() {
        driver.executeScript("window.scrollBy(0,500)");
        waitutil.closeAdIfPresent();
        waitutil.click(viewproduct);
        waitutil.closeAdIfPresent();
        waitutil.sendKeys(quantityInput, "2");
        waitutil.click(addtocart);
        waitutil.click(viewcart);
    }
}
