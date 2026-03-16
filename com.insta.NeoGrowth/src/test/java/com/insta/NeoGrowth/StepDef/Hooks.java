package com.insta.NeoGrowth.StepDef;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import com.insta.GenericUtils.Driver;

import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

public class Hooks extends Driver{
	
	@Before
	public void StartBrowser() throws IOException, InterruptedException {
		String br = readConfig("browser");
		   String qaurl =readConfig("URL");
		openBrowser(br,qaurl );
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	}
	
	@After
	public void AfterScenario() {
		 
		driver.quit();
	}
	
	@AfterStep
	public void AddScreenshot(Scenario scenario) throws IOException {
		
		if(scenario.isFailed()) {
			
			File sourcepath = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
			byte[] filecontent = FileUtils.readFileToByteArray(sourcepath);
			scenario.attach(filecontent,"image/png", "image");
			
		}
	}
}
