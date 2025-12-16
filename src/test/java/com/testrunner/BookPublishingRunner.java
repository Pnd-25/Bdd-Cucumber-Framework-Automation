package com.testrunner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.DataProvider;

@CucumberOptions(
    features = "src/test/resources/appfeatures/bookPublishing.feature",
    glue = {"com.stepdefinitions", "com.hooks"},
    plugin = {"pretty", "html:target/cucumber-reports/book-publish-report.html",
              "json:target/cucumber-reports/book-publish-report.json"},
 
    monochrome = true,
    dryRun = false
)
public class BookPublishingRunner extends AbstractTestNGCucumberTests {
    
    @Override
    @DataProvider(parallel = true)
    public Object[][] scenarios() {
        return super.scenarios();
    }
}
