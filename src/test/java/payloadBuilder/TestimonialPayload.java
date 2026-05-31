package payloadBuilder;

import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

import static io.restassured.RestAssured.given;

public class TestimonialPayload {

    public static String createPayload(String title, String content,
                                       int rating, int isPublic) {

        return "{ \"title\": \"" + title + "\", " +
                "\"content\": \"" + content + "\", " +
                "\"rating\": " + rating + ", " +
                "\"isPublic\": " + isPublic + " }";
    }

    public static String updatePayload(String title, String content,
                                       int rating) {

        return "{ \"title\": \"" + title + "\", " +
                "\"content\": \"" + content + "\", " +
                "\"rating\": " + rating + " }";
    }

//    public static RequestSpecification authOnlyPayload(String token) {
//        return given()
//                .header("Authorization", "Bearer" + token);
//    }
}
