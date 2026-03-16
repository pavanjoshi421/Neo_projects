package com.insta.POM;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;
import org.openqa.selenium.support.PageFactory;

import com.insta.GenericUtils.Driver;

public class InstaAllPage extends Driver{
	
	@FindBy(xpath = "(//input[@name='mobile-number'])[2]")
	private WebElement MobilenumberTF;
	@FindAll({
	    @FindBy(xpath = "(//input[@id='agreement'])[2]"),
	    @FindBy(xpath = "(//input[@id='agreement'])[1]"),
	    @FindBy(css = "input#agreement")
	})
	private WebElement agreementnotebox;
	@FindBy(xpath ="(//button[@id='apply-now-button'])[2]")
	private WebElement ApplyNowButton;
	
	@FindBy(xpath = "(//input[@type='number'])[position() >= 7 and position() <= 12]")
	private List<WebElement> otpBoxes;
	
	@FindBy(xpath="(//button[@id='submit-verify-otp'])[2]")
	private WebElement verifybutton;
	
	@FindBy(xpath="//input[@class='rounded-sm p-3 ml-3 mr-3 w-3/4 md:w-full']")
	private WebElement Pincode;
	
	@FindBy(xpath = "//input[@type='email']")
	private WebElement Emailaddress;
	
	@FindBy(xpath = "//button[text()='Verify']")
	private WebElement VerifyButton;
	
	@FindBy(xpath = "//input[@class='rounded-sm p-3 ml-3 w-full']")
	private WebElement BusinessName;
	
	@FindBy(xpath = "//button[text()='Next']")
	private WebElement NextButton;
	
	@FindBy(xpath="//input[@placeholder='XXXXX0000X']")
	private WebElement PanNumber;
	
	@FindBy(xpath="//input[@placeholder='Name on Pan Card']")
	private WebElement PanName;
	
	@FindBy(xpath="//input[@placeholder='Fathers Full Name']")
	private WebElement PanFatherName;
	
	@FindAll({
	@FindBy(xpath="//input[@placeholder='DD/MM/YYYY']"),
	@FindBy(xpath="(//input[@class='rounded-sm p-3 w-full input-shadow'])[2]")
	})
	private WebElement PanDOB;
	
//	@FindBy(xpath="")
//	private WebElement 
//	
//	@FindBy(xpath="")
//	private WebElement 
//	
//	@FindBy(xpath="")
//	private WebElement 
	
	
	
	
	
	
	
	  

	

	

	public InstaAllPage(WebDriver driver) {
		   this.driver=driver;
		   PageFactory.initElements(driver,this);
	   }
	
	   public WebElement getMobilenumberTF() {
			return MobilenumberTF;
		}


		public WebElement getAgreementnotebox() {
			return agreementnotebox;
		}


		public WebElement getApplyNowButton() {
			return ApplyNowButton;
		}


		 public List<WebElement> getOtpBoxes() {
				return otpBoxes;
			}


		public WebElement getVerifybutton() {
			return verifybutton;
		}
		
		public WebElement getPincode() {
			return Pincode;
		}
	
		public WebElement getEmailaddress() {
			return Emailaddress;
		}

		public WebElement getVerifyButton() {
			return VerifyButton;
		}

		public WebElement getBusinessName() {
			return BusinessName;
		}

		public WebElement getNextButton() {
			return NextButton;
		}
	
		public WebElement getPanNumber() {
			return PanNumber;
		}

		public WebElement getPanName() {
			return PanName;
		}

		public WebElement getPanFatherName() {
			return PanFatherName;
		}

		public WebElement getPanDOB() {
			return PanDOB;
		}
	
	
	
	
	
	
	
	
	
	
	
	
	

}
