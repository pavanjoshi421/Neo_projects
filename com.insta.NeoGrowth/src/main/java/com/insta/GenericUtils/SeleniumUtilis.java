package com.insta.GenericUtils;


import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;



import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class SeleniumUtilis extends Driver{
	
	public JavascriptExecutor jsExecutor = (JavascriptExecutor) driver;
	public static RequestSpecification Requestspec;
	public Connection connection;

	

	/**
	 * This method is used to explicitly wait for till visibility of locators
	 * 
	 * @author Pavan.Joshi
	 * @param xpath
	 * @param duration
	 */
	public void explicitVisibilityWait(String xpath, int duration) {
		try {
			WebDriverWait wdWait = new WebDriverWait(driver, Duration.ofSeconds(duration));
			wdWait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(xpath)));
		} catch (Exception e) {
			Assert.fail("Element not found :" + xpath + "|Error - " + e);
		}
	}
	
	/**
	 * This method is used to explicitly wait for till visibility of locators
	 * @author Anoop K
	 * @param webElement
	 * @param duration
	 */

	public void explicitVisibilityWait(WebElement webElement, int duration) {
		try {
			WebDriverWait wdWait = new WebDriverWait(driver, Duration.ofSeconds(duration));
			wdWait.until(ExpectedConditions.visibilityOf(webElement));
		} catch (Exception e) {
			Assert.fail("Element not found :" + webElement + "|Error - " + e);
		}
	}

	/**
	 * This method is used to explicitly wait for till visibility of locators
	 * @author Anoop K
	 * @param  list
	 * @param duration
	 */
	public void explicitVisibilityWaitList(List<WebElement> list, int duration) {
		try {
			WebDriverWait wdWait = new WebDriverWait(driver, Duration.ofSeconds(duration));
			wdWait.until(ExpectedConditions.visibilityOfAllElements(list));
		} catch (Exception e) {
			Assert.fail("Element not found :" + list + "|Error - " + e);
		}
	}

	public void AcceptAlert() {
		try {
			driver.switchTo().alert().accept();
		} catch (Exception e) {
			Assert.fail("Alert not present : " + e);
		}
	}

	public void CancelAlert() {
		try {
			driver.switchTo().alert().dismiss();
		} catch (Exception e) {
			Assert.fail("Alert not present : " + e);
		}
	}

	public void alertPresentWait(int duration) {

		try {
			WebDriverWait wdWait = new WebDriverWait(driver, Duration.ofSeconds(duration));
			wdWait.until(ExpectedConditions.alertIsPresent());
		} catch (Exception e) {
			Assert.fail("Alert not present : " + e);
		}

	}

	/**
	 * 
	 * @author Pavan.Joshi
	 * @param element
	 */
	public void moveToElement(WebElement element) {
		try {
			Actions action = new Actions(driver);
			action.moveToElement(element).click().perform();

		} catch (Exception e) {
			Assert.fail("Element not found " + element + "|Error - " + e);
		}
	}
	
	public void moveToElementwithoutclick(WebElement element) {
		Actions action = new Actions(driver);
		action.moveToElement(element).perform();
	}


	/**
	 * This method is used to select dropdown option by text
	 * 
	 * @author Vinay.Gaonkar
	 * @param element
	 * @param to      get
	 */
	public synchronized void selectByText(WebElement element, String Text) {
		try {
			Select selecttext = new Select(element);
			selecttext.selectByVisibleText(Text);

		} catch (Exception e) {
			Assert.fail("Unable to select  " + Text);
		}
	}

	/**
	 * This method is used to select dropdown option by value
	 * 
	 * @author Vinay.Gaonkar
	 * @param element
	 * @param value
	 */

	public synchronized void selectByvalue(WebElement element, String value) {
		try {
			Select selectvalue = new Select(element);
			selectvalue.selectByValue(value);
		} catch (Exception e) {
			Assert.fail("Unable to select  " + value);
		}

	}

	/**
	 * 
	 * This method is used to select dropdown option by index
	 * 
	 * @author Vinay.Gaonkar
	 */
	public synchronized void selectByindex(WebElement element, int index) {
		try {
			Select selectindex = new Select(element);
			selectindex.selectByIndex(index);
		} catch (Exception e) {
			Assert.fail("Unable to select  " + index);
		}
	}

	public void clickCheckBox(WebElement element, String elementname) {

		if (element.isSelected()) {
			Assert.assertTrue(elementname, true);
			;
		} else {
			element.click();
		}
	}

	/**
	 * This method is used to scrollthepage till element locates
	 * 
	 * @author Vinay.Gaonkar
	 * @param element
	 * @param elementName
	 */
	public void scrollToElement(WebElement element, String elementName) {
		try {
			jsExecutor.executeScript("arguments[0].scrollIntoView(true);", element);
		} catch (Exception e) {
			Assert.fail("unable to scroll" + elementName);
		}
	}

	/**
	 * This method is used getalloptions presents in dropdownlist
	 * 
	 * @author Vinay.Gaonkar
	 * @param element
	 */
	public void togetoptionspresentindropdown(WebElement element) {

		Select select = new Select(element);
		List<WebElement> options = select.getOptions();
		System.out.println("Options present in" + element + "dropdown");
		for (WebElement b : options) {
			System.out.println(b.getText());
		}
	}

	/**
	 * This Method is handle alert popup with accept button
	 * 
	 * @author Vinay.Gaonkar
	 */
	public void Alertpopupclickokbutton() {
		driver.switchTo().alert().accept();
	}

	/**
	 * This Method is used to handle alert popup with dismiss button
	 */

	public void AlertpopupclickCancelbutton() {
		driver.switchTo().alert().dismiss();
	}

	/**
	 * @author NG3109
	 * @param calenderbutton
	 * @param Monthyear
	 * @param monthyear
	 * @param forwardbutton1
	 * @param h
	 */
	public void clickdatefromcalenderpopup(WebElement calenderbutton, WebElement Monthyear, String monthyear,
			WebElement forwardbutton1, String h) {
		calenderbutton.click();
		while (true) {
			String text = Monthyear.getText();
			if (text.equals(monthyear)) {
				break;
			} else {
				forwardbutton1.click();
				{
				}
			}
		}
		WebElement day = driver.findElement(By.xpath("//a[normalize-space()=" + h + "]"));
		day.click();
	}

	/**
	 * This method Used to handle the windows and child windows
	 * 
	 * @author Pavan.Joshi
	 * 
	 */
	public void windowHandle() {
		String parent = driver.getWindowHandle();
		Set<String> s = driver.getWindowHandles();
		Iterator<String> I1 = s.iterator();
		{
			while (I1.hasNext()) {
				String child_window = I1.next();
				if (!parent.equals(child_window)) {
					driver.switchTo().window(child_window);
					driver.manage().window().maximize();
					System.out.println(driver.switchTo().window(child_window).getTitle());
					
				}
			}
		}

	}

	public void swithparentwindow() {
		String parent = driver.getWindowHandle();
		driver.switchTo().window(parent);
	}

	public void getwindowtitle() {
		String parent = driver.getWindowHandle();
		Set<String> allwindows = driver.getWindowHandles();
		// System.out.println(ab);
		for (String window : allwindows) {
			if (!parent.equals(window)) {
				driver.switchTo().window(window);

			}

		}
	}
	

   
	/**
	 * This method is used to log as well as to hit the url and contenttype JSON
	 * 
	 * @author Vinay.Gaonkar
	 * @return
	 * @throws IOException
	 */
	public RequestSpecification requestspecifications() throws IOException {

		if (Requestspec == null) {
			PrintStream Log = new PrintStream(new FileOutputStream("log.text"));
			Requestspec = new RequestSpecBuilder().setBaseUri(readConfig("api"))
					.addFilter(RequestLoggingFilter.logRequestTo(Log))
					.addFilter(ResponseLoggingFilter.logResponseTo(Log)).setContentType(ContentType.JSON).build();
			return Requestspec;

		}
		return Requestspec;

	}

	public String getJsonPath(Response response, String key) {
		String respon = response.asString();
		JsonPath js = new JsonPath(respon);
		return js.get(key).toString();
	}

	/**
	 * This Method is used to connect database with Instance
	 * 
	 * @author Vinay.Gaonkar
	 * @throws SQLException
	 * @throws IOException
	 */
	public void mysqlconnector() throws SQLException, IOException {

		// driver dr- new driver()
		connection = DriverManager.getConnection(readConfig("Instance"), readConfig("DBUSername"),
				readConfig("DBPassword"));

	}

	/**
	 * This method is used to Executequery with database
	 * 
	 * @author Vinay.Gaonkar
	 * @param query1
	 * @param coloumname
	 * @return String
	 * @throws SQLException
	 * @throws IOException
	 */
	public String executequery(String query1, String coloumname) throws SQLException, IOException {

		mysqlconnector();
		Statement statement = connection.createStatement();
		ResultSet resultset = statement.executeQuery(query1);
		resultset.next();
		String coloumnvalue = resultset.getString(coloumname);
		
		return coloumnvalue;

	}
	
	
//	/**
//     * Method to search and click on an element based on the input text,
//     * clicking the "Show More" button after every 7 elements.
//     *
//     * @param searchBarXPath XPath of the search bar
//     * @param searchText Text to search
//     * @param elementsXPath XPath of the elements to search in
//     * @param showMoreButtonXPath XPath of the "Show More" button
//     */
//    public void searchAndClick(String searchBarXPath, String searchText, String elementsXPath, String showMoreButtonXPath) {
//        try {
//            // Enter the search text into the search bar
//            WebElement searchBar = driver.findElement(By.xpath(searchBarXPath));
//            searchBar.clear(); // Clear any existing text
//            searchBar.sendKeys(searchText);
//
//            boolean elementFound = false;
//            int clickCounter = 0;
//
//            // Loop until the element is found or no more "Show More" button is available
//            while (true) {
//                // Fetch the list of elements
//                List<WebElement> elements = driver.findElements(By.xpath(elementsXPath));
//
//                // Iterate through the list to find the matching element
//                for (int i = clickCounter; i < elements.size(); i++) {
//                    WebElement element = elements.get(i);
//
//                    // Click "Show More" every 7th element
//                    if ((i + 1) % 7 == 0) {
//                        try {
//                            WebElement showMoreButton = driver.findElement(By.xpath(showMoreButtonXPath));
//                            showMoreButton.click();
//                            System.out.println("Clicked on 'Show More' button after " + (i + 1) + " elements.");
//                            Thread.sleep(1000); // Wait for elements to load
//                        } catch (Exception e) {
//                            System.out.println("No 'Show More' button available or failed to click.");
//                        }
//                    }
//
//                    // Check if the element matches the search text
//                    if (element.getText().equalsIgnoreCase(searchText)) {
//                        element.click();
//                        System.out.println("Clicked on the element: " + element.getText());
//                        elementFound = true;
//                        break;
//                    }
//                }
//
//                // Break the outer loop if the element is found
//                if (elementFound) {
//                    break;
//                }
//
//                // Check if the "Show More" button is still available
//                try {
//                    WebElement showMoreButton = driver.findElement(By.xpath(showMoreButtonXPath));
//                    showMoreButton.click();
//                    System.out.println("Clicked on 'Show More' button to load more elements.");
//                    Thread.sleep(1000); // Wait for elements to load
//                } catch (Exception e) {
//                    System.out.println("No more 'Show More' button available. Search ended.");
//                    break;
//                }
//            }
//
//            if (!elementFound) {
//                System.out.println("No matching element found for the text: " + searchText);
//            }
//
//        } catch (Exception e) {
//            System.err.println("An error occurred: " + e.getMessage());
//        }
//    }
	
	
	
	/**
	 * 
	 * @param searchBarXPath
	 * @param searchText
	 * @param elementsXPath
	 * @param showMoreButtonXPath
	 */
       
	public void searchAndClick(String searchBarXPath, String searchText, String elementsXPath, String showMoreButtonXPath) {
	    try {
	        // Enter the search text
	        WebElement searchBar = driver.findElement(By.xpath(searchBarXPath));
	        searchBar.clear();
	        searchBar.sendKeys(searchText);

	        boolean elementFound = false;
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	        // Loop until element is found or no "Show More" button
	        while (true) {
	            // Wait for elements to be visible
	            List<WebElement> elements = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath(elementsXPath)));

	            // Iterate over elements
	            for (WebElement element : elements) {
	                // Check if the element matches the search text
	                if (element.getText().equalsIgnoreCase(searchText)) {
	                    wait.until(ExpectedConditions.elementToBeClickable(element)).click();
	                    System.out.println("Clicked on the element: " + element.getText());
	                    elementFound = true;
	                    break;
	                }
	            }

	            if (elementFound) break; // Exit loop if element is found

	            // Try clicking "Show More" button
	            try {
	                WebElement showMoreButton = driver.findElement(By.xpath(showMoreButtonXPath));
	                wait.until(ExpectedConditions.elementToBeClickable(showMoreButton)).click();
	                System.out.println("Clicked on 'Show More' button to load more elements.");
	            } catch (Exception e) {
	                System.out.println("No 'Show More' button available. Ending search.");
	                break; // Exit loop if no more "Show More" button
	            }
	        }

	        if (!elementFound) {
	            System.out.println("No matching element found for the text: " + searchText);
	        }

	    } catch (Exception e) {
	        System.err.println("An error occurred: " + e.getMessage());
	    }
	}
	
	
	 public static void selectDate(WebDriver driver, String calendarTrigger, String dateToSelect) {
	        // Open the calendar
	        driver.findElement(By.xpath(calendarTrigger)).click();

	        // Parse the target date
	        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
	        LocalDate targetDate = LocalDate.parse(dateToSelect, formatter);

	        // Extract day, month, and year
	        int targetDay = targetDate.getDayOfMonth();
	        int targetMonth = targetDate.getMonthValue();
	        int targetYear = targetDate.getYear();

	        // Locate calendar components
	        WebElement currentMonthYear = driver.findElement(By.cssSelector("selector-for-month-year")); // Adjust selector
	        WebElement nextButton = driver.findElement(By.cssSelector("selector-for-next-button"));     // Adjust selector
	        WebElement prevButton = driver.findElement(By.cssSelector("selector-for-prev-button"));     // Adjust selector

	        // Extract displayed month and year
	        String displayedMonthYear = currentMonthYear.getText();
	        LocalDate displayedDate = parseDisplayedDate(displayedMonthYear); // Helper method to parse month/year

	        // Navigate to the correct month/year
	        while (!displayedDate.isEqual(targetDate.withDayOfMonth(1))) {
	            if (displayedDate.isBefore(targetDate.withDayOfMonth(1))) {
	                nextButton.click();
	            } else {
	                prevButton.click();
	            }
	            displayedMonthYear = currentMonthYear.getText();
	            displayedDate = parseDisplayedDate(displayedMonthYear);
	        }

	        // Select the day
	        List<WebElement> days = driver.findElements(By.cssSelector("selector-for-days")); // Adjust selector
	        for (WebElement day : days) {
	            if (day.getText().equals(String.valueOf(targetDay))) {
	                day.click();
	                break;
	            }
	        }
	    }

	    /**
	     * Parses the displayed month/year string into a LocalDate representing the first day of that month.
	     *
	     * @param displayedMonthYear The month/year string from the calendar widget
	     * @return LocalDate representing the first day of the displayed month
	     */
	    private static LocalDate parseDisplayedDate(String displayedMonthYear) {
	        DateTimeFormatter displayFormatter = DateTimeFormatter.ofPattern("MMMM yyyy"); // Adjust based on format
	        return LocalDate.parse("01 " + displayedMonthYear, displayFormatter);
	    }
	    
   
	    
}   
	



