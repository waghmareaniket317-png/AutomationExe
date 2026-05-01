package com.skillio.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;
import com.skillio.utils.WaitUtils;

import java.util.List;

public class CartPage {

    private RemoteWebDriver driver;
    private WaitUtils wait;

    // ── Locators ────────────────────────────────────────────────
    private By cartRows        = By.cssSelector("#cart_info_table tbody tr");
    private By emptyCartMsg    = By.id("empty_cart");
    private By deleteBtn       = By.className("cart_quantity_delete");
    private By quantityCell    = By.className("cart_quantity");
    private By totalPriceCell  = By.className("cart_total_price");
    private By priceCell       = By.className("cart_price");

    // Product detail page
    private By qtyInput        = By.id("quantity");
    private By addToCartBtn    = By.xpath("//button[@class='btn btn-default cart']");
    private By viewCartLink    = By.xpath("//u[text()='View Cart']");

    public CartPage(RemoteWebDriver driver) {
        this.driver = driver;
        this.wait   = new WaitUtils(driver);
    }

    /** Set quantity on product detail page then add to cart and view cart */
    public CartPage addProductWithQuantity(int qty) {
        WebElement qtyEl = wait.waitForVisibility(qtyInput);
        qtyEl.clear();
        // Qty 0 or negative: browser min="1" will clamp to 1, so we send as-is
        qtyEl.sendKeys(String.valueOf(qty));
        wait.click(addToCartBtn);
        wait.click(viewCartLink);
        return this;
    }

    /** Navigate to product #2 detail page and add it (multi-item test) */
    public CartPage addSecondProduct() {
        driver.get("https://automationexercise.com/product_details/2");
        wait.closeAdIfPresent();
        WebElement qtyEl = wait.waitForVisibility(qtyInput);
        qtyEl.clear();
        qtyEl.sendKeys("1");
        wait.click(addToCartBtn);
        wait.click(viewCartLink);
        return this;
    }

    public int getCartItemCount() {
        return driver.findElements(cartRows).size();
    }

    public String getFirstItemQuantity() {
        List<WebElement> qtyCells = driver.findElements(quantityCell);
        if (qtyCells.isEmpty()) return "0";
        // quantity is inside a <button> inside the td
        String raw = qtyCells.get(0).getText().trim();
        return raw.isEmpty() ? "1" : raw;
    }

    /** Validate that each row's total = unit price × quantity */
    public boolean isTotalPriceCorrect() {
        List<WebElement> prices = driver.findElements(priceCell);
        List<WebElement> totals = driver.findElements(totalPriceCell);
        List<WebElement> qtys   = driver.findElements(quantityCell);
        if (prices.isEmpty()) return false;
        for (int i = 0; i < prices.size(); i++) {
            double price = parseMoney(prices.get(i).getText());
            int    qty   = parseQty(qtys.get(i).getText());
            double total = parseMoney(totals.get(i).getText());
            if (Math.abs((price * qty) - total) > 0.5) return false;
        }
        return true;
    }

    private double parseMoney(String text) {
        // Format: "Rs. 500" → 500.0
        return Double.parseDouble(text.replaceAll("[^0-9.]", "").trim());
    }

    private int parseQty(String text) {
        String clean = text.replaceAll("[^0-9]", "").trim();
        return clean.isEmpty() ? 1 : Integer.parseInt(clean);
    }

    public CartPage removeFirstItem() {
        wait.click(deleteBtn);
        try { Thread.sleep(1000); } catch (InterruptedException ignored) {}
        return this;
    }

    public boolean isEmptyCartMessageDisplayed() {
        return wait.isDisplayed(emptyCartMsg);
    }
}
