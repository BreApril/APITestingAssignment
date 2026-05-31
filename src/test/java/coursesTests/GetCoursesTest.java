package coursesTests;

import commons.Paths;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import requestBuilder.TestimonialRequestBuilder;
import requestBuilder.UserRequestBuilder;

public class GetCoursesTest {

    @BeforeClass
    public void setup() {
        UserRequestBuilder.loginUser(Paths.EMAIL, Paths.PASSWORD);
    }

    @Test
    public void getCoursesTest() {
        Response response = TestimonialRequestBuilder.getCourses(
                UserRequestBuilder.userToken, "beginner", "automation");

        Assert.assertEquals(response.getStatusCode(), 200);
        Assert.assertTrue(response.jsonPath().getBoolean("success"));
        Assert.assertNotNull(response.jsonPath().getList("data.courses"));
    }
}
