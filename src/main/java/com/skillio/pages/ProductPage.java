package com.skillio.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.remote.RemoteWebDriver;
import com.skillio.utils.WaitUtils;

public class ProductPage {

    private RemoteWebDriver driver;
    private WaitUtils wait;

    // ── Locators ────────────────────────────────────────────────
    private By productsNav      = By.xpath("//a[@href='/products']");
    private By searchBox        = By.id("search_product");
    private By searchBtn        = By.id("submit_search");
    private By productWrapper   = By.className("product-image-wrapper");
    private By productInfoH2    = By.cssSelector(".productinfo h2");
    private By productDetailH2  = By.cssSelector(".product-information h2");

    // Category sidebar
    private By womenCategory = By.xpath("//a[normalize-space()='Women']");
    private By dressLink     = By.xpath("//a[contains(@href,'category_products/1')]");
    private By menCategory   = By.xpath("//a[normalize-space()='Men']");
    private By jeansLink     = By.xpath("//a[contains(@href,'category_products/6')]");
    private By kidsCategory  = By.xpath("//a[normalize-space()='Kids']");

    public ProductPage(RemoteWebDriver driver) {
        this.driver = driver;
        this.wait   = new WaitUtils(driver);
    }

    public ProductPage navigateToProducts() {
        wait.closeAdIfPresent();
        wait.click(productsNav);
        wait.closeAdIfPresent();
        return this;
    }

    public ProductPage searchProduct(String keyword) {
        wait.sendKeys(searchBox, keyword);
        wait.click(searchBtn);
        return this;
    }

    public boolean isProductListLoaded() {
        return wait.isDisplayed(productWrapper);
    }

    public int getSearchResultCount() {
        return driver.findElements(productInfoH2).size();
    }

    public boolean isProductDetailVisible() {
        return wait.isDisplayed(productDetailH2);
    }

    /** Click the first "View Product" link on the listing page */
    public ProductPage openFirstProduct() {
        wait.click(By.xpath("(//a[contains(@href,'product_details')])[1]"));
        return this;
    }

    public ProductPage navigateWomenDress() {
        wait.click(womenCategory);
        wait.click(dressLink);
        return this;
    }

    public ProductPage navigateMenJeans() {
        wait.click(menCategory);
        wait.click(jeansLink);
        return this;
    }

    public ProductPage navigateKids() {
        wait.click(kidsCategory);
        return this;
    }

    /** Navigate directly to a product URL that does not exist */
    public String openBrokenProductLink() {
        driver.get("https://automationexercise.com/product_details/99999");
        return driver.getTitle();
    }
}
