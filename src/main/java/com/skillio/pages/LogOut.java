package com.skillio.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.remote.RemoteWebDriver;
import com.skillio.utils.WaitUtils;

public class LogOut {

    private WaitUtils waitutil;

    By logout  = By.xpath("//a[normalize-space()='Logout']");
    By loginBtn= By.cssSelector("i.fa-lock");

    public LogOut(RemoteWebDriver driver) {
        this.waitutil = new WaitUtils(driver);
    }

    /** Clicks the Logout link in the nav bar */
    public void logout() {
        waitutil.click(logout);
    }

    /** Returns true if the Login/Signup link is visible (confirms logged out) */
    public boolean isLoggedOut() {
        return waitutil.isDisplayed(loginBtn);
    }
}
