package basicTests;

import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;
import requestBuilder.UserRequestBuilder;

public class UserLoginTest {

    @Test
    public void loginIsSuccessfull() {
        Response response = UserRequestBuilder.loginUser("haybreapril@gmail.com",
                "@12345678");

        Assert.assertEquals(response.getStatusCode(), 200, "Expected status 200");
        Assert.assertTrue(response.jsonPath().getBoolean("success"),
                "Login should return success: true");
        Assert.assertNotNull(UserRequestBuilder.userToken,
                "Token should not be null");
    }
}
