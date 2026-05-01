package com.skillio.base;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

public class Keyword {

    public static RemoteWebDriver driver;

    /** Launch browser by name: "chrome" | "firefox" | "edge" */
    public static void openbrowser(String browsername) {
        if (browsername.equalsIgnoreCase("chrome")) {
            driver = new ChromeDriver();
        } else if (browsername.equalsIgnoreCase("firefox")) {
            driver = new FirefoxDriver();
        } else if (browsername.equalsIgnoreCase("edge")) {
            driver = new EdgeDriver();
        } else {
            throw new IllegalArgumentException("Browser not supported: " + browsername);
        }
    }

    /** Capture screenshot to /screenshots folder; returns file path */
    public static String takeScreenshot(String testName) {
        File src  = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        String sanitized = testName.replaceAll("[^a-zA-Z0-9_\\-]", "_");
        String path = "screenshots/" + sanitized + "_" + System.currentTimeMillis() + ".png";
        File dest = new File(path);
        dest.getParentFile().mkdirs();
        try {
            FileUtils.copyFile(src, dest);
        } catch (IOException e) {
            System.err.println("Screenshot failed: " + e.getMessage());
        }
        return path;
    }
}
