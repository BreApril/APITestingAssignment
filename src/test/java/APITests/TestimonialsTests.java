package APITests;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

    public class TestimonialsTests {

        String baseURL = "https://www.ndosiautomation.co.za/APIDEV";
        String userToken;
        String testimonialId;

        @Test(priority = 1)
        public void userLoginTest() {

            String loginPath = "/login";
            String loginPayload = "{\n" +
                    "  \"email\": \"haybreapril@gmail.com\",\n" +
                    "  \"password\": \"@12345678\"\n" +
                    "}";

            Response response = RestAssured.given()
                    .baseUri(baseURL)
                    .basePath(loginPath)
                    .header("Content-Type", "application/json")
                    .body(loginPayload)
                    .log().all()
                    .post()
                    .then().extract().response();

            int statusCode = response.getStatusCode();
            System.out.println("Status Code: " + statusCode);
            System.out.println("Response Body: " + response.getBody().asString());
            Assert.assertEquals(statusCode, 200, "Expected status code 200");

            userToken = response.jsonPath().getString("data.token");
        }
    }

