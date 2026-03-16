package com.insta.NeoGrowth.StepDef;


import java.time.Duration;
import java.util.List;
import java.util.Set;

import org.apache.poi.hssf.record.PageBreakRecord.Break;
import org.jspecify.annotations.Nullable;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.insta.GenericUtils.Driver;
import com.insta.GenericUtils.JavaUtils;
import com.insta.GenericUtils.SeleniumUtilis;
import com.insta.POM.InstaAllPage;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import lombok.With;

public class InstaStepDef extends Driver {
	
	InstaAllPage InstaLeadCreation=new InstaAllPage(driver);
	SeleniumUtilis Utils=new SeleniumUtilis();
	private String businessname;
	 public static final String RESET = "\u001B[0m"; // Reset to default
	    public static final String RED = "\u001B[31m";
	    public static final String GREEN = "\u001B[32m";
	    public static final String YELLOW = "\u001B[33m";
	    public static final String BLUE = "\u001B[34m";
	    public static final String CYAN = "\u001B[36m";
	    public static final String PURPLE = "\u001B[35m";
	    public static final String BRIGHT_RED = "\u001B[91m";
	

	@Given("Enter Mobile Number")
	public void enter_mobile_number() throws InterruptedException {
		//driver.findElement(By.xpath("//button[@id='allow']")).click();
		try {
            // Locate and switch to the iframe
            WebElement iframeElement = driver.findElement(By.xpath("/html[1]/body[1]/webengagedata[1]/div[1]/iframe[3]"));
            driver.switchTo().frame(iframeElement);

            // Perform actions inside the iframe
            driver.findElement(By.id("allow")).click(); // Example: Click a button inside the iframe

            // Switch back to the main content
            driver.switchTo().defaultContent();

        } catch (Exception e) {
            System.out.println("Error handling iframe: " + e.getMessage());
        } 
		Thread.sleep(3000);
		InstaLeadCreation.getMobilenumberTF().sendKeys(new JavaUtils().getrandommobilenumber());
	}

	@Given("click on the agreement check box")
	public void click_on_the_agreement_check_box() {
		InstaLeadCreation.getAgreementnotebox().click();
	}

	@When("click on the Apply Now button")
	public void click_on_the_apply_now_button() throws InterruptedException {
	InstaLeadCreation.getApplyNowButton().click();
		
		
	}

	@Then("OTP text fields should be visible")
	public void otp_text_fields_should_be_visible() {
		

	}

	@Given("Enter the OTP")
	public void enter_the_otp() throws InterruptedException {
		String otp = "123456";
        for (int i = 0; i < otp.length(); i++) {
        	InstaLeadCreation.getOtpBoxes().get(i).sendKeys(String.valueOf(otp.charAt(i)));
        }
        Thread.sleep(10000);
	}

	@When("click on the Verify button")
	public void click_on_the_verify_button() throws InterruptedException {
		InstaLeadCreation.getVerifybutton().click();
		Thread.sleep(10000);
	}

	@Then("Quick Eligibility Check page should be visible")
	public void quick_eligibility_check_page_should_be_visible() {
	    
	}

	@Given("Enter Pin Code of your Business location {string}")
	public void enter_pin_code_of_your_business_location(String string) {
		InstaLeadCreation.getPincode().sendKeys(string);
	}

	@Given("Enter your Email Address {string}")
	public void enter_your_email_address(String string) {
		InstaLeadCreation.getEmailaddress().sendKeys(string);
	}

	@Given("Enter your Business Name  {string}")
	public void enter_your_business_name(String string) {
		InstaLeadCreation.getBusinessName().sendKeys(string);
	}

	@When("user click on the Next button")
	public void user_click_on_the_next_button() throws InterruptedException {
		
		
		Thread.sleep(5000);
		InstaLeadCreation.getNextButton().click();
		Thread.sleep(5000);
	}

	@Then("Please enter your Business PAN page should be visible")
	public void please_enter_your_business_pan_page_should_be_visible() {
	    
	}

	@Given("Enter the business PAN into Provide your business PAN here text field")
	public void enter_the_business_pan_into_provide_your_business_pan_here_text_field() {
		InstaLeadCreation.getPanNumber().sendKeys("BAKPJ7151C");
	}

	@Given("Enter the PAN name into Name on Pan Card textfield")
	public void enter_the_pan_name_into_name_on_pan_card_textfield() {
	  InstaLeadCreation.getPanName().sendKeys("Rajesh Ramdin Gupta"); 
	}

	@Given("Enter the DOB into the Date Of Birth field")
	public void enter_the_dob_into_the_date_of_birth_field() {
	   InstaLeadCreation.getPanDOB().sendKeys("18/10/1989");
	}

	@Given("Enter the Fathers name into the Fathers Full Name field")
	public void enter_the_fathers_name_into_the_fathers_full_name_field() {
	    InstaLeadCreation.getPanFatherName().sendKeys("Ramdin Gupta");
	    }

	@When("first time user click on the Next button PAN details should be saved backend")
	public void first_time_user_click_on_the_next_button_pan_details_should_be_saved_backend() {
	    InstaLeadCreation.getNextButton().click();
	    //driver.findElement(By.xpath("//img[@src='/svg/checkbox-unchecked.svg']")).click();
	    //driver.findElement(By.xpath("//button[@id='continue-with-preferred-gst']")).click();
	    //driver.findElement(By.xpath("//button[@id='skip-with-preffered-gst']")).click();
	    driver.findElement(By.xpath("//button[text()='Close']")).click();
	}

	@Then("second time user click on the Next button Page should be navigate to Quick Eligibility Check page")
	public void second_time_user_click_on_the_next_button_page_should_be_navigate_to_quick_eligibility_check_page() throws InterruptedException {
		Thread.sleep(3000);
		 InstaLeadCreation.getNextButton().click();
	}

	@Given("user select What is your Occupation?")
	public void user_select_what_is_your_occupation() {
		driver.findElement(By.xpath("//p[text()='Business Owner']")).click();
	    System.out.println("By default selected as Business Owner");
	}

	@Given("user click on the What is your Type of Business?")
	public void user_click_on_the_what_is_your_type_of_business() throws InterruptedException {
		//WebElement searchbarxpath = driver.findElement(By.xpath("//input[@placeholder='Search']"));
		//List<WebElement> searchtext = driver.findElements(By.xpath("//div[@class='grid grid-cols-2 grid-rows-2 gap-4 mx-auto md:grid-cols-3 lg:grid-cols-4 lg:gap-6 lg:w-3/4']"));
    	//WebElement showmoreBtnXpath = driver.findElement(By.xpath("//button[text()='Show more']"));	
		
		WebElement searchbarxpath = driver.findElement(By.xpath("//input[@placeholder='Search']"));
		searchbarxpath.sendKeys("Apparel");
		driver.findElement(By.xpath("//p[text()='Apparel']")).click();
		
	}

	@Given("user click on the How old is your Business?")
	public void user_click_on_the_how_old_is_your_business() {
      driver.findElement(By.xpath("//img[@src=\"/svg/arrow-down.svg\"]")).click();
      driver.findElement(By.xpath("//input[@value=\">36 months\"]")).click();
		}


	@Then("page should be navigate to Quick Eligibility Check Business Nature page")
	public void page_should_be_navigate_to_quick_eligibility_check_business_nature_page() {
	    
	}

	@Given("user select the Business Nature")
	public void user_select_the_business_nature() throws InterruptedException {
		WebElement BusinessNature = driver.findElement(By.xpath("//select[@class='px-4 py-3 w-full']"));
	    Utils.selectByvalue(BusinessNature, "1");
	    Thread.sleep(5000);
	   
	}

	@When("user click on the Next page")
	public void user_click_on_the_next_page() throws InterruptedException {
		Thread.sleep(3000);
		 InstaLeadCreation.getNextButton().click();
		 Thread.sleep(3000);
		// driver.findElement(By.xpath("//button[@id='qe-skip-gst']")).click();
	}

	@Then("page should be navigate to Do you have following registered Business documents? page")
	public void page_should_be_navigate_to_do_you_have_following_registered_business_documents_page() {
	 
	}

	@Given("user click on the yes button for Do you have following registered Business documents?")
	public void user_click_on_the_yes_button_for_do_you_have_following_registered_business_documents() {
	   driver.findElement(By.xpath("//button[text()='Yes']")).click();
	}

	@Then("What is your purpose of taking loan? page should be visible")
	public void what_is_your_purpose_of_taking_loan_page_should_be_visible() {
	    driver.findElement(By.xpath("//p[text()='Purchase Of Inventory']")).click();
	}

	@Given("user select the What is your purpose of taking loan?")
	public void user_select_the_what_is_your_purpose_of_taking_loan() {
	    driver.findElement(By.xpath("//p[text()='Purchase Of Inventory']")).click();
	}

	@Then("page should be navigate to Verify Your Business Details page")
	public void page_should_be_navigate_to_verify_your_business_details_page() {
	    
	}

	@Given("check user already enter business name")
	public void check_user_already_enter_business_name() {
		 businessname = driver.findElement(By.xpath("//input[@name='business-name']")).getText();
		
	}

	@Given("click on the Trading name is same as registered name check box")
	public void click_on_the_trading_name_is_same_as_registered_name_check_box() {
		try {
		    WebElement checkbox = driver.findElement(By.xpath("//input[@type='checkbox']"));

		    if (checkbox.isSelected()) {
		        System.out.println("Checkbox is already selected.");
		    } else {
		        checkbox.click();
		        System.out.println("Checkbox is now selected.");
		    }
		} catch (Exception e) {
		    System.out.println("An error occurred while interacting with the checkbox: " + e.getMessage());
		}	
	}
	

	@Then("validate business name matching with trading name")
	public void validate_business_name_matching_with_trading_name() {
		String TradingName = driver.findElement(By.xpath("(//div[@class='flex items-center rounded-sm bg-white p-2 input-shadow pl-4 md:pl-6 lg:pl-8'])[2]")).getText();
		org.testng.Assert.assertEquals(TradingName,businessname);
		System.out.println(GREEN +"Both Trading name and Business name are matched"+RESET);
	}

	@Then("Enter the Business Registration Date")
	public void enter_the_business_registration_date() {
		driver.findElement(By.xpath("(//input[@placeholder='Enter here'])[3]")).sendKeys("07AAAPA0039K1Z9");
		
	    WebElement businessRegisterDate = driver.findElement(By.xpath("//input[@placeholder='DD/MM/YYYY']"));
	    businessRegisterDate.clear();
	    businessRegisterDate.sendKeys("07/07/2007");
	}

	@Then("Enter Business Address")
	public void enter_business_address() {
	  WebElement Businessaddress = driver.findElement(By.xpath("//input[@name='business-address']")); 
	  Businessaddress.clear();
	  Businessaddress.sendKeys("2ND FLOOR, HOUSE NO- 252,253 & 254, KH NO- 23/6, BLOCK- A, BY PASS & GT KARNAL ROAD, Swaroop Nagar, Bangalore North, Bangalore-560078");
	  }

	@Then("Enter pin code")
	public void enter_pin_code() {
	   WebElement pincode = driver.findElement(By.xpath("(//input[@class='rounded-sm p-3 ml-3 w-full'])[6]"));
	   pincode.clear();
	   pincode.sendKeys("560078");
	}

	@Then("page should be navigate the Individual & Business KYC page")
	public void page_should_be_navigate_the_individual_business_kyc_page() {
	    
//		String currentUrl = driver.getCurrentUrl();
//		System.out.println(currentUrl);
	}

	@Given("user need to do KYC verification")
	public void user_need_to_do_kyc_verification() throws InterruptedException {
		
		// Click on "Continue with Digital KYC"
	    Thread.sleep(3000);
	    driver.findElement(By.xpath("//button[text()='Continue with Digital KYC']")).click();
	    Thread.sleep(8000);

	    String parentWindow = driver.getWindowHandle(); // Store parent window handle
	    Set<String> allWindows = driver.getWindowHandles();

	    for (String windowHandle : allWindows) {
	        if (!windowHandle.equals(parentWindow)) {
	            // Switch to child window
	            driver.switchTo().window(windowHandle);

	            // Add a short wait to ensure child window is ready
	            //Thread.sleep(2000);

	            try {
	                // Attempt to close the child window
	                JavascriptExecutor js = (JavascriptExecutor) driver;
	                js.executeScript("window.close();");
	            } catch (Exception e) {
	                System.out.println("Failed to close the child window: " + e.getMessage());
	            }
	        }
	    }

	    // Switch back to the parent window
	    driver.switchTo().window(parentWindow);
	    //Thread.sleep(2000);    
	}

	@Then("page should navigate to the Individual & Business KYC page  #use kyc API to bypass the kyc page")
	public void page_should_navigate_to_the_individual_business_kyc_page_use_kyc_api_to_bypass_the_kyc_page() throws InterruptedException {
		// Click on "Continue with Manual KYC"
		driver.findElement(By.xpath("//button[text()='Continue with Manual KYC']")).click();
		Thread.sleep(4000);
		driver.findElement(By.xpath("//p[text()='Upload Frontside of PAN Card']")).sendKeys("C:\\Users\\NG3109\\OneDrive - NeoGrowth Credit Pvt. Ltd\\Documents\\CLAIM_PROCEDURE.jfif");
		
		
	}

}
