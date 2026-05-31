package payloadBuilder;

import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

import static io.restassured.RestAssured.given;

public class TestimonialPayload {

    public static RequestSpecification createPayload(String token, String title, String content,
                                                     int rating, int isPublic) {

        return given()
                .header("Authorization", "Bearer" + token)
                .contentType(ContentType.JSON)
                .body("{ \"Title\": \"" + title + "\", " +
                            "\"Content\": \"" + content + "\", " +
                            "\"Rating\": " + rating + ", " +
                            "\"IsPublic\": " + isPublic + " }");
    }

    public static RequestSpecification updatePayload(String token, String title, String content,
                                                     int rating) {

        return given()
                .header("Authorization", "Bearer" + token)
                .contentType(ContentType.JSON)
                .body("{ \"Title\": \"" + title + "\", " +
                        "\"Content\": \"" + content + "\", " +
                        "\"Rating\": " + rating + " }");
    }

    public static RequestSpecification authOnlyPayload(String token) {
        return given()
                .header("Authorization", "Bearer" + token);
    }
}
