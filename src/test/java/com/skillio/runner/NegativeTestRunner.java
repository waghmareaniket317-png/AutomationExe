package com.skillio.runner;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

/**
 * Negative Test Runner – runs only @negative tagged scenarios
 *
 * mvn test -Dtest=NegativeTestRunner
 */
@RunWith(Cucumber.class)
@CucumberOptions(
    features = "src/test/resources/features",
    glue     = "com.skillio",
    tags     = "@negative",
    plugin   = {
        "pretty",
        "html:target/negative-report.html",
        "json:target/negative-cucumber.json",
        "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm"
    },
    monochrome = true
)
public class NegativeTestRunner {
}
