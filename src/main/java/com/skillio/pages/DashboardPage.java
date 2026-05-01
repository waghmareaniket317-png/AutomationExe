package com.skillio.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.remote.RemoteWebDriver;
import com.skillio.utils.WaitUtils;

public class DashboardPage {

    private RemoteWebDriver driver;
    private WaitUtils wait;

    // ── Locators ────────────────────────────────────────────────
    private By products = By.xpath("//a[@href='/products']");
    private By men      = By.xpath("//a[normalize-space()='Men']");
    private By tshirts  = By.xpath("//a[normalize-space()='Tshirts']");

    public DashboardPage(RemoteWebDriver driver) {
        this.driver = driver;
        this.wait   = new WaitUtils(driver);
    }

    /**
     * Navigates: Home → Products → Men → Tshirts.
     * Used by E2E and Checkout flows to reach a product details page.
     */
    public void dashboardpage() {
        wait.closeAdIfPresent();
        wait.click(products);
        wait.closeAdIfPresent();
        driver.executeScript("window.scrollBy(0,500)");
        wait.closeAdIfPresent();
        wait.click(men);
        wait.closeAdIfPresent();
        wait.click(tshirts);
        wait.closeAdIfPresent();
    }
}
