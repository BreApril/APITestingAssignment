package requestBuilder;

import commons.Paths;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import payloadBuilder.UserPayload;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

import static io.restassured.RestAssured.given;

public class UserRequestBuilder {

    private static final Properties config = new Properties();

    static {
        try {
            InputStream input = UserRequestBuilder.class
                    .getClassLoader()
                    .getResourceAsStream("config.properties");
            config.load(input);
        } catch (IOException e) {
            throw new RuntimeException("Could not load config.properties", e);
        }
    }

    public static String userToken;

    public static Response loginUser(String email, String password) {
        RestAssured.baseURI = Paths.BASE_URL;

        Response response = given()
                .basePath(Paths.BASE_PATH)
                .contentType(ContentType.JSON)
                .body(UserPayload.loginPayload(email, password))
                .when()
                .post(Paths.LOGIN)
                .then()
                .extract().response();

        userToken = response.jsonPath().getString("data.token");
        return response;
    }
}