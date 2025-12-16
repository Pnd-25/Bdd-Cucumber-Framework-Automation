package com.testrunner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		
			    features = {"src/test/resources/appfeatures/login.feature"},
			    glue = {"com.stepdefinitions", "com.hooks"}, // ✅ Must match package name of LoginSteps.java
			    plugin = {"pretty", "html:target/cucumber-report.html", "json:target/cucumber.json"},
			    monochrome = true
			)


public class LoginRunner extends AbstractTestNGCucumberTests {
}