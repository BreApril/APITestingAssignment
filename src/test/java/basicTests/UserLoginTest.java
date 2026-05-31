package basicTests;

import commons.Paths;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;
import requestBuilder.UserRequestBuilder;

public class UserLoginTest {

    @Test
    public void loginIsSuccessfull() {
        Response response = UserRequestBuilder.loginUser(Paths.EMAIL, Paths.PASSWORD);

        Assert.assertEquals(response.getStatusCode(), 200, "Expected status 200");
        Assert.assertTrue(response.jsonPath().getBoolean("success"),
                "Login should return success: true");
        Assert.assertNotNull(UserRequestBuilder.userToken,
                "Token should not be null");
    }
}
