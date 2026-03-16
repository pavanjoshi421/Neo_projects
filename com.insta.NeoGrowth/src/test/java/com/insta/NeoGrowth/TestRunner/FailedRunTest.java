package com.insta.NeoGrowth.TestRunner;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions
        (
           features = "@target/Failed_Scenarios.txt", 
           glue = {"com.crm.NeoGrowthstepDef"},
           tags="@smokescenarios",
           monochrome=true,
           plugin= {"pretty",
        		   "html:target/cucumber.html",
        		   "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:",
        		   "rerun:target/Failed_Scenarios.txt" }
       )
public class FailedRunTest {

}
