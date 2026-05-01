package com.skillio.base;

import static com.skillio.base.Keyword.driver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

public class Hooks {

	// public static driver;

	@Before
	public void launchbrowser() {
		Keyword.openbrowser("firefox");
		System.out.println("🔥 Launching Browser...");

		driver.manage().window().maximize();
		driver.get("https://automationexercise.com/");
	}

	@After
	public void quitbrowser(Scenario scenario) {
		if (scenario.isFailed()) {
			byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
			scenario.attach(screenshot, "image/png", scenario.getName());
		}

		if (driver != null) {
			driver.quit();
		}
	}

}