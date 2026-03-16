package com.insta.NeoGrowth.TestRunner;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions
        (
           features = "src/test/java/com/insta/NeoGrowth/Features/InstaLeadCreationFlow.feature",  
           glue = {"com.insta.NeoGrowth.StepDef"},
           tags="@instaflow",
           monochrome=true,
           plugin= {"pretty",
        		   "html:target/cucumber.html",
        		   "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"
                        }
   
       )
          
public class JunitRunnerTest {
	

}
