package com.insta.GenericUtils;

import java.io.FileInputStream;

import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.DesiredCapabilities;
import io.github.bonigarcia.wdm.WebDriverManager;

public class Driver {
	public  WebDriver driver = getWebDriver();
	private static ThreadLocal<WebDriver> threadDriver = new ThreadLocal<WebDriver>();
	//private static DesiredCapabilities capabilities;
	public static Properties prop;

	/**
	 * This Method is used to fetchData From Properties File
	 * 
	 * @param key
	 * @return
	 * @throws IOException
	 * @author NG3109
	 */

	public String readConfig(String key) throws IOException {
		try {
			prop = new Properties();
			FileInputStream fileinput = new FileInputStream(IpathConstants.Proppath);
			prop.load(fileinput);
			return prop.getProperty(key);

		} catch (Exception e) {
			return null;

		}
	}

	/**
	 * This Method is used to LaunchBrowser
	 * 
	 * @param browser
	 * @param URL
	 * @author Pavan.Joshi
	 * @throws InterruptedException
	 */

	public void openBrowser(String browser, String URL) throws InterruptedException {
		//DesiredCapabilities capabilities;
		switch (browser) {
		case ("firefox"):
			threadDriver.set(setFireFoxDriverLocal());
			break;
		case ("chrome"):
			threadDriver.set(setChromeDriverLocal());
			break;
			
		case("msedge"):
			threadDriver.set(setmsedge());
		    
		break;

		default:
			Assert.fail("invalid browser");
		}
		

		
		driver.manage().deleteAllCookies();
		//driver.manage().window().setSize(new Dimension(1024, 768));
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(40));
		Thread.sleep(5000);
		driver.get(URL);
		Thread.sleep(5000);
		
		System.out.println(driver.getTitle());	
	}

	/**
	 * This Method is used for SetFireFoxDriver
	 * 
	 * @return
	 * @author Pavan.Joshi
	 */

	    private WebDriver setFireFoxDriverLocal() {
		FirefoxOptions options = new FirefoxOptions();
		options.addArguments("-private");

		WebDriverManager.firefoxdriver().setup();
		driver = new FirefoxDriver(options);
		return driver;
	}

	/**
	 * This Method is used for SetChromeDriver
	 * 
	 * @return
	 * @author Pavan.Joshi
	 */
	    private WebDriver setChromeDriverLocal() {
		DesiredCapabilities capabilities = new DesiredCapabilities();
		capabilities.setAcceptInsecureCerts(true);
		
		
	
		ChromeOptions options = new ChromeOptions();
		options.merge(capabilities);
		options.addArguments("--allow-running-insecure-content");
		options.addArguments("--ignore-ssl-errors");
		options.addArguments("--disable-extensions");  // Disable extensions
		options.addArguments("--no-sandbox");         // Bypass OS security model if needed
		options.addArguments("--disable-dev-shm-usage");  // Handle limited resource environments
	    options.addArguments("--ignore-certificate-errors");	
		options.addArguments("--disable-web-security");
		options.addArguments("--incognito");
		options.addArguments("--allow-insecure-localhost");
		options.addArguments("test-type");
        options.addArguments("--start-maximized");

		WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver(options);
        return driver;
	}
	
	/**
	 * This Method is used for MS_Edge_Driver
	 * @return
	 * @author NG3109
	 * @throws InterruptedException 
	 */
	     private WebDriver setmsedge() throws InterruptedException {
	  
	     EdgeOptions options=new EdgeOptions();
//		options.addArguments("--disable-infobars");
//     options.addArguments("--use-fake-ui-for-media-stream");
//     options.addArguments("--enable-geolocation");
//      options.addArguments("--allow-geolocation");  // Allow geolocation
//      options.addArguments("--no-sandbox");
    options.addArguments("--guest");	
	 options.addArguments("private");
	 Map < String, Object > prefs = new HashMap < String, Object > ();
	    Map < String, Object > profile = new HashMap < String, Object > ();
	    Map < String, Object > contentSettings = new HashMap < String, Object > ();

	    // SET CHROME OPTIONS
	    // 0 - Default, 1 - Allow, 2 - Block
	    contentSettings.put("geolocation", 1);
	    profile.put("managed_default_content_settings", contentSettings);
	    prefs.put("profile", profile);
	    options.setExperimentalOption("prefs", prefs);

		WebDriverManager.edgedriver().setup();
		driver = new EdgeDriver(options);
		return driver;
	}
	     
	/**
	 * `
	 * @author NG3109
	 * @return
	 */

	public static WebDriver getWebDriver() {
		// System.out.println("WebDriver "+threadDriver.get());
		return threadDriver.get();
	}

}
