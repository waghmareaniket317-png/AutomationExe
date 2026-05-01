package com.skillio.runner;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

/**
 * Smoke Test Runner – runs only @smoke tagged scenarios
 * Use in CI/CD for quick sanity checks
 *
 * mvn test -Dtest=SmokeTestRunner
 */
@RunWith(Cucumber.class)
@CucumberOptions(
    features = "src/test/resources/features",
    glue     = "com.skillio",
    tags     = "@smoke",
    plugin   = {
        "pretty",
        "html:target/smoke-report.html",
        "json:target/smoke-cucumber.json",
        "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm"
    },
    monochrome = true
)
public class SmokeTestRunner {
}
