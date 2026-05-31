package requestBuilder;

import commons.Paths;
import io.restassured.response.Response;
import payloadBuilder.UserPayload;

public class UserRequestBuilder {

    public static String userToken;

    public static Response loginUser(String email, String password) {
        Response response = UserPayload.loginPayload(email, password)
                .baseUri(Paths.BASE_URL)
                .basePath(Paths.BASE_PATH)
                .when()
                    .post(Paths.LOGIN)
                .then()
                    .extract().response();

        userToken = response.jsonPath().getString("data.token");
        return response;
    }
}
