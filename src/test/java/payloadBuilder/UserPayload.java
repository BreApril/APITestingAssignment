package payloadBuilder;

import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

import static io.restassured.RestAssured.given;

public class UserPayload {

//    public static RequestSpecification loginPayload(String email, String password) {
//        return given()
//                .contentType(ContentType.JSON)
//                .body("{ \"email\": \"" + email + "\", + " +
//                        "\"password\": \"" + password + "\" }");
//    }

        public static String loginPayload(String email, String password) {
            return "{ \"email\": \"" + email + "\", \"password\": \"" + password + "\" }";
        }
}

