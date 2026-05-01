package com.skillio.runner;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

/**
 * ================================================================
 * Main Cucumber TestRunner – AutomationExercise Enhanced Suite
 *
 * Tag Guide:
 *   All tests        : (remove tags line or use @smoke,@positive,@negative)
 *   Smoke only        : @smoke
 *   Positive only     : @positive
 *   Negative only     : @negative
 *   User module       : @user
 *   Product module    : @product
 *   Cart module       : @cart
 *   Checkout module   : @checkout
 *   Contact module    : @contact
 *   End-to-End        : @e2e
 *
 * Run from terminal:Z
 *   mvn test -Dcucumber.filter.tags="@smoke"
 *   mvn test -Dcucumber.filter.tags="@negative"
 *   mvn test -Dcucumber.filter.tags="@e2e"
 * ================================================================
 */
@RunWith(Cucumber.class)
	

		@CucumberOptions(
			    features = "src/test/resources/features",
			    glue = {"com.skillio.stepdefination", "com.skillio.base"},  // ✅ ADD THIS
			//    tags = "@smoke,@positive,@negative,@user,@product,@cart,@checkout,@contact,@e2e",  // ✅ ALL TAGS
    plugin   = {
    		 "pretty",
    		    "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm",
    		    "rerun:target/failed.txt"
    },
    monochrome = true
)
public class TestRunner {
}
