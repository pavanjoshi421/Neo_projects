Feature: Lead Created from Insta Application End To End Scenario

  @instaflow
  Scenario Outline: Creating Lead

    Given Enter Mobile Number
    And click on the agreement check box
    When click on the Apply Now button
    Then OTP text fields should be visible
    #------------------------------------------------------------------------------------------------------------------------------
    Given Enter the OTP
    When click on the Verify button
    Then Quick Eligibility Check page should be visible
    #-----------------------------------------------------------------------------------------------------------------------------
    Given Enter Pin Code of your Business location "<postal code>"
    And Enter your Email Address "<Email>"
    And Enter your Business Name  "<Business name>"
    When user click on the Next button
    Then Please enter your Business PAN page should be visible
    #----------------------------------------------------------------------------------------------------------------------------------
    Given Enter the business PAN into Provide your business PAN here text field
    And Enter the PAN name into Name on Pan Card textfield
    And Enter the DOB into the Date Of Birth field
    And Enter the Fathers name into the Fathers Full Name field
    When first time user click on the Next button PAN details should be saved backend
    Then second time user click on the Next button Page should be navigate to Quick Eligibility Check page
    #-------------------------------------------------------------------------------------------------------------------------------------
    Given user select What is your Occupation?
    And user click on the What is your Type of Business?
    And user click on the How old is your Business?
    When user click on the Next button
    Then page should be navigate to Quick Eligibility Check Business Nature page
    #-------------------------------------------------------------------------------------------------------------------------------
    Given user select the Business Nature
    When user click on the Next page
    Then page should be navigate to Do you have following registered Business documents? page
    #----------------------------------------------------------------------------------------------------------------------------
    Given user click on the yes button for Do you have following registered Business documents?
    Then What is your purpose of taking loan? page should be visible
    #--------------------------------------------------------------------------------------------------------------------------------
    Given user select the What is your purpose of taking loan?
    When user click on the Next button
    Then page should be navigate to Verify Your Business Details page
    #-----------------------------------------------------------------------------------------------------------------------------
    Given check user already enter business name
    And click on the Trading name is same as registered name check box
    Then validate business name matching with trading name
    And Enter the Business Registration Date
    And Enter Business Address
    And Enter pin code
    When user click on the Next button
    Then page should be navigate the Individual & Business KYC page
    #--------------------------------------------------------------------------------------------------------------------------
    Given user need to do KYC verification
    Then page should navigate to the Individual & Business KYC page  #use kyc API to bypass the kyc page
    
    
    
    
    
    
    
    
    

    Examples: 
      | postal code | Email                    | Business name |
      |      560078 | pavan.joshi@neogrowth.in | Dudes Fresh   |
