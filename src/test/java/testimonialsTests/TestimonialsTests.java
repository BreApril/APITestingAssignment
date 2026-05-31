package testimonialsTests;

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
        @Test(priority = 2)
        public void createTestimonialTest() {

            String createPath = "/testimonials";
            String createPayload = "{\n" +
                    "  \"title\": \"Great Course!\",\n" +
                    "  \"content\": \"I really enjoyed the learning experience.\",\n" +
                    "  \"rating\": 5,\n" +
                    "  \"isPublic\": true\n" +
                    "}";

            Response response = RestAssured.given()
                    .baseUri(baseURL)
                    .basePath(createPath)
                    .header("Content-Type", "application/json")
                    .header("Authorization", "Bearer " + userToken)
                    .body(createPayload)
                    .log().all()
                    .post()
                    .then().extract().response();

            int statusCode = response.getStatusCode();
            System.out.println("Status Code: " + statusCode);
            System.out.println("Response Body: " + response.getBody().asString());
            Assert.assertEquals(statusCode, 201, "Expected status code 201");

            // Positive assertions
            Assert.assertEquals(response.jsonPath().getBoolean("success"), true);
            Assert.assertNotNull(response.jsonPath().getString("data.Id"));

            // Negative assertion
            Assert.assertNotEquals(response.jsonPath().getString("data.Status"), "approved");

            testimonialId = response.jsonPath().getString("data.Id");
        }
        @Test(priority = 3)
        public void updateTestimonialTest() {

            String updatePath = "/testimonials/" + testimonialId;
            String updatePayload = "{\n" +
                    "  \"title\": \"Updated Course Review!\",\n" +
                    "  \"content\": \"After more thought, this course was absolutely amazing.\",\n" +
                    "  \"rating\": 5,\n" +
                    "  \"isPublic\": true\n" +
                    "}";

            Response response = RestAssured.given()
                    .baseUri(baseURL)
                    .basePath(updatePath)
                    .header("Content-Type", "application/json")
                    .header("Authorization", "Bearer " + userToken)
                    .body(updatePayload)
                    .log().all()
                    .put()
                    .then().extract().response();

            int statusCode = response.getStatusCode();
            System.out.println("Status Code: " + statusCode);
            System.out.println("Response Body: " + response.getBody().asString());
            Assert.assertEquals(statusCode, 200, "Expected status code 200");

            // Positive assertions
            Assert.assertEquals(response.jsonPath().getBoolean("success"), true);
            Assert.assertEquals(response.jsonPath().getString("data.Title"), "Updated Course Review!");

            // Negative assertion
            Assert.assertNotEquals(response.jsonPath().getString("data.Title"), "Great Course!");
        }
        @Test(priority = 4)
        public void deleteTestimonialTest() {

            String deletePath = "/testimonials/" + testimonialId;

            Response response = RestAssured.given()
                    .baseUri(baseURL)
                    .basePath(deletePath)
                    .header("Content-Type", "application/json")
                    .header("Authorization", "Bearer " + userToken)
                    .log().all()
                    .delete()
                    .then().extract().response();

            int statusCode = response.getStatusCode();
            System.out.println("Status Code: " + statusCode);
            System.out.println("Response Body: " + response.getBody().asString());
            Assert.assertEquals(statusCode, 200, "Expected status code 200");

            // Positive assertions
            Assert.assertEquals(response.jsonPath().getBoolean("success"), true);
            Assert.assertEquals(response.jsonPath().getString("message"), "Testimonial deleted successfully");

            // Negative assertion
            Assert.assertNull(response.jsonPath().getString("data"));
        }
        @Test(priority = 5)
        public void getCoursesTest() {

            Response response = RestAssured.given()
                    .baseUri(baseURL)
                    .basePath("/courses")
                    .header("Content-Type", "application/json")
                    .queryParam("level", "beginner")
                    .queryParam("category", "automation")
                    .log().all()
                    .get()
                    .then().extract().response();

            int statusCode = response.getStatusCode();
            System.out.println("Status Code: " + statusCode);
            System.out.println("Response Body: " + response.getBody().asString());
            Assert.assertEquals(statusCode, 200, "Expected status code 200");

            // Positive assertions
            Assert.assertEquals(response.jsonPath().getBoolean("success"), true);
            Assert.assertTrue(response.jsonPath().getList("data.courses").size() > 0);
            Assert.assertEquals(response.jsonPath().getString("data.courses[0].Level"), "beginner");

            // Negative assertion
            Assert.assertNotEquals(response.jsonPath().getString("data.courses[0].Level"), "advanced");
        }
    }

