package com.skillio.runner;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
    features = "@target/failed.txt",   // 👈 important
    glue = "com.skillio.stepdefination",
    plugin = {
    		 "pretty",
    		    "rerun:target/failed.txt",
    		    "summary"
    }
)
public class FailedRunner {
}