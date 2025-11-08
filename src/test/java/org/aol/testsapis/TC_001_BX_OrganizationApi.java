package org.aol.testsapis;

import org.aol.testbase.BaseClass;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.response.Response;
import io.restassured.path.json.JsonPath;

import static io.restassured.RestAssured.*;

import java.io.IOException;
import java.util.List;

public class TC_001_BX_OrganizationApi extends BaseClass {
 
    private int tenantId;

   
    // Method to get tenant ID based on country code
    @Test
    public int testGetTenantIds(String countryCode ) throws IOException, InterruptedException {
        
        String tenantApiUrl = "https://qa-bx.artofliving.org/rest/v1/tenant";
        Thread.sleep(2000);
//       String countrycode1 = properties.getProperty("countryCode").toUpperCase();
       
        // Make the API request and capture the response
        Response response = given()
                .header("Authorization", "Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJpc3MiOiJzdXBhYmFzZS1kZW1vIiwicm9sZSI6ImFub24iLCJleHAiOjE5ODM4MTI5OTZ9.CRXP1A7WOeoJeXxjNni43kdQwgnWNReilDMblYTn_I0")  // Passing the header directly
                .param("code","eq."+countryCode.toUpperCase())  // Passing the country code dynamically
                .when()
                .get(tenantApiUrl);
        System.out.println("countryCode1 :"+ countryCode.toUpperCase());
        // Assert that the response status code is 200 (OK)
        int statusCode = response.getStatusCode();
        Assert.assertEquals(statusCode, 200, "Expected status code is 200");

        // Parse the JSON response
        JsonPath jsonResponse = response.jsonPath();

        // Extract tenantId
       String tenantId1 = jsonResponse.getString("id");
       tenantId=Integer.parseInt(tenantId1.replace("[","").replace("]",""));
        // Print the extracted tenantId
        System.out.println("Tenant ID: " + tenantId);

        return tenantId;  // Return tenantId for use in the next test
    }


    // Method to get organization details based on tenant ID
    @Test
    public void testGetOrganization() {
//        String tenantId = testGetTenantIds();  // Get tenant ID from the previous method
        String baseUrl = "https://qa-bx.artofliving.org/rest/v1/organization?select=*&order=name.asc&tenant_id=eq.1";

        // Make the API request and capture the response
        Response response = given()
                .header("Authorization", "Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJpc3MiOiJzdXBhYmFzZS1kZW1vIiwicm9sZSI6ImFub24iLCJleHAiOjE5ODM4MTI5OTZ9.CRXP1A7WOeoJeXxjNni43kdQwgnWNReilDMblYTn_I0")  // Passing the header directly
                .queryParam("tenant_id", "eq."+tenantId)  // Pass the tenant ID obtained dynamically
                .queryParam("select", "name")
                .when()
                .get(baseUrl);
      
//         Assert that the response status code is 200 (OK)
        int statusCode = response.getStatusCode();
        Assert.assertEquals(statusCode, 200, "Expected status code is 200");

        // Parse the JSON response
        JsonPath jsonResponse = response.jsonPath();
        System.out.println("response Names: " + jsonResponse);
        // Extract organization names
        List<String> organizationNames = jsonResponse.getList("name");

        // Print the extracted organization names
        
        System.out.println("Organization Names: " + organizationNames);
    }
}


