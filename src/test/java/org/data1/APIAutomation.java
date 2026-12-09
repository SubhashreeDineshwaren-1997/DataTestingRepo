package org.data1;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import java.util.*;

public class APIAutomation {
   @Test
   public void createContact(){

       RestAssured.baseURI =
               "https://backend.leadconnectorhq.com";

       // Attribution Source
       Map<String, Object> attribution = new HashMap<>();
       attribution.put("sessionSource", "CRM UI");
       attribution.put("medium", "manual");
       attribution.put("mediumId", null);
    // Internal Source
       Map<String, Object> internalSource = new HashMap<>();
       internalSource.put("type", "manual_addition");
       internalSource.put("id", "tkgswVqIasjwM4Ub5amo");
       internalSource.put("userName", "Candidate test");

       // Request Payload
       Map<String, Object> requestBody = new HashMap<>();

       requestBody.put("customFields", new ArrayList<>());
       requestBody.put("firstName", "Raj");
       requestBody.put("lastName", "Priya");
       requestBody.put("email", "priyaajay123@gmail.com");
       requestBody.put("locationId", "AdlCbHOjQCb7jN3CAg0X");

       requestBody.put("attributionSource", attribution);
       requestBody.put("internalSource", internalSource);

       // API Request
       Response response =
               given()
                   .header("Content-Type", "application/json")
                   .header("Accept", "application/json")
                   .body(requestBody)
               .when()
                   .post("/contacts/")
               .then()
                   .log().all()
                   .statusCode(201)
                   .extract()
                   .response();

       // Response Validation
       response.then()
               .body("contact.firstName", equalTo("ajay"))
               .body("contact.lastName", equalTo("Raj"))
               .body("contact.email", equalTo("ajay123@gmail.com"))
               .body("contact.locationId",
                       equalTo("AdlCbHOjQCb7jN3CAg0X"))
               .body("contact.type", equalTo("lead"))
               .body("contact.deleted", equalTo(false));

       // Extract Contact ID
       String contactId =
               response.jsonPath().getString("contact.id");

       System.out.println("Created Contact ID: " + contactId);
}
}
