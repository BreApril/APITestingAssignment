package testimonialsTests;

import commons.Paths;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import requestBuilder.TestimonialRequestBuilder;
import requestBuilder.UserRequestBuilder;

public class TestimonialsTests {

    @BeforeClass
    public void setup() {
        UserRequestBuilder.loginUser(Paths.EMAIL, Paths.PASSWORD);
    }

    @Test(priority = 1)
    public void createTestimonialTest() {
        Response response = TestimonialRequestBuilder.createTestimonial(UserRequestBuilder.userToken,
                "Great Course!",
                "I really enjoyed the learning experience.",
                5, 1);

        Assert.assertEquals(response.getStatusCode(), 201);
        Assert.assertTrue(response.jsonPath().getBoolean("success"));
        Assert.assertNotNull(TestimonialRequestBuilder.testimonialId,
                "Testimonial ID should not be null");
    }

    @Test(priority = 2, dependsOnMethods = "createTestimonialTest")
    public void updateTestimonialTest() {
        Response response = TestimonialRequestBuilder.updateTestimonial(
                UserRequestBuilder.userToken,
                TestimonialRequestBuilder.testimonialId,
                "Updated Course Review!",
                "After more thought, this course was absolutely amazing.",
                5);

        Assert.assertEquals(response.getStatusCode(), 200);
        Assert.assertTrue(response.jsonPath().getBoolean("success"));
        Assert.assertEquals(
                response.jsonPath().getString("data.Title"),
                "Updated Course Review!");
    }

    @Test(priority = 3, dependsOnMethods = "createTestimonialTest")
    public void deleteTestimonialTest() {
        Response response = TestimonialRequestBuilder.deleteTestimonial(
                UserRequestBuilder.userToken,
                TestimonialRequestBuilder.testimonialId);

        Assert.assertEquals(response.getStatusCode(), 200);
        Assert.assertTrue(response.jsonPath().getBoolean("success"));
        Assert.assertEquals(
                response.jsonPath().getString("message"),
                "Testimonial deleted successfully");
    }
}

