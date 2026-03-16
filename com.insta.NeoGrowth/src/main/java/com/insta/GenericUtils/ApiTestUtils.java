package com.insta.GenericUtils;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

import io.restassured.response.Response;



public class ApiTestUtils {
	
	
      /**
       * This Method is generic API request  
       * @author NG3109
       *
       */
	public class RequestSpecificationProvider {

	    private RequestSpecification req;

	    public RequestSpecification getRequestSpecification(String baseUri, String logFileName) throws IOException {
	        if (req == null) {
	            PrintStream log = new PrintStream(new FileOutputStream(logFileName));
	            req = new RequestSpecBuilder()
	                    .setBaseUri(baseUri)
	                    .addFilter(RequestLoggingFilter.logRequestTo(log))
	                    .addFilter(ResponseLoggingFilter.logResponseTo(log))
	                    .setContentType(ContentType.JSON)
	                    .build();
	        }
	        return req;
	    }
	}
	
              /**
               * this method validate the status code for API response
               * @param response
               * @param expectedStatusCode
               */
	    public static void validateStatusCode(Response response, int expectedStatusCode) {
	        response.then().statusCode(expectedStatusCode);
	    }
	    
           /**
            * this method validate content type for API header
            * @param response
            * @param expectedContentType
            */
	    public static void validateContentType(Response response, String expectedContentType) {
	        response.then().contentType(expectedContentType);
	    }
            
	    /**
	     * this method validate header name and value of the headers
	     * @param response
	     * @param headerName
	     * @param expectedHeaderValue
	     */
	    public static void validateHeader(Response response, String headerName, String expectedHeaderValue) {
	        response.then().header(headerName, equalTo(expectedHeaderValue));
	    }

	    /**
	     * this method validate the json value
	     * @param response
	     * @param jsonPath
	     * @param expectedValue
	     */
	    public static void validateResponseBodyField(Response response, String jsonPath, Object expectedValue) {
	        response.then().body(jsonPath, equalTo(expectedValue));
	    }

	      
	   

	    /**
	     * this method to make a POST request with a payload and validate the response status code
	     * @param reqSpec
	     * @param endpoint
	     * @param payload
	     * @param expectedStatusCode
	     */
	   
	    public static void makePostRequestAndValidateStatusCode(RequestSpecification reqSpec, String endpoint, Object payload, int expectedStatusCode) {
	        Response response = given().spec(reqSpec).body(payload).when().post(endpoint);
	        validateStatusCode(response, expectedStatusCode);
	    }
	    
	}



