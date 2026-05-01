package com.skillio.utils;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitUtils {

    private RemoteWebDriver driver;
    private WebDriverWait   wait;

    private static final int TIMEOUT_SECONDS = 15;

    public WaitUtils(RemoteWebDriver driver) {
        this.driver = driver;
        this.wait   = new WebDriverWait(driver, Duration.ofSeconds(TIMEOUT_SECONDS));
    }

    // ── Waits ──────────────────────────────────────────────────────

    public WebElement waitForVisibility(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public WebElement waitForClickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    public WebElement waitForPresence(By locator) {
        return wait.until(ExpectedConditions.presenceOfElementLocated(locator));
    }

    public boolean waitForTitle(String title) {
        return wait.until(ExpectedConditions.titleContains(title));
    }

    public boolean waitForUrl(String url) {
        return wait.until(ExpectedConditions.urlContains(url));
    }

    // ── Core Actions ───────────────────────────────────────────────

    /**
     * Safe click:
     *  1. Try normal Selenium click (waits for clickability)
     *  2. On any exception, scroll element into view and JS-click
     *     (bypasses overlay ads that block normal clicks)
     */
    public void click(By locator) {
        try {
            waitForClickable(locator).click();
        } catch (Exception e) {
            WebElement element = waitForPresence(locator);
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].scrollIntoView(true);", element);
            js.executeScript("arguments[0].click();", element);
        }
    }

    /**
     * Clear the field first, then type the given text.
     */
    public void sendKeys(By locator, String text) {
        WebElement element = waitForVisibility(locator);
        element.clear();
        element.sendKeys(text);
    }

    /**
     * Returns the visible text of an element.
     */
    public String getText(By locator) {
        return waitForVisibility(locator).getText();
    }

    /**
     * Returns true if the element exists and is currently visible.
     * Returns false (no exception thrown) if it is absent or hidden.
     */
    public boolean isDisplayed(By locator) {
        try {
            return driver.findElement(locator).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    // ── Ad Blocker ─────────────────────────────────────────────────

    /**
     * Removes Google Ads iframes and ad containers from the DOM via JS.
     * AutomationExercise.com injects ads that intercept clicks – call
     * this whenever ads might be covering the element you need.
     */
    public void closeAdIfPresent() {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript(
            "document.querySelectorAll(" +
            "\"iframe, [id^='aswift'], [id^='google_ads'], .adsbygoogle\"" +
            ").forEach(el => el.remove());"
        );
    }
}
