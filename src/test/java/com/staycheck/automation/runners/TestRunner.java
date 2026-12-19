package com.staycheck.automation.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.DataProvider;

/**
 * Override tags from the command line, e.g.
 *   mvn test -Dcucumber.filter.tags="@api"
 *   mvn test -Dcucumber.filter.tags="@mobile"
 */
@CucumberOptions(
        features = "src/test/resources/features",
        glue = {"com.staycheck.automation.stepdefinitions", "com.staycheck.automation.hooks"},
        tags = "not @mobile",
        plugin = {
                "pretty",
                "html:target/reports/cucumber.html",
                "json:target/reports/cucumber.json",
                "rerun:target/rerun.txt",
                "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"
        })
public class TestRunner extends AbstractTestNGCucumberTests {
    @Override
    @DataProvider(parallel = false)
    public Object[][] scenarios() { return super.scenarios(); }
}
