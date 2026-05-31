package requestBuilder;

import commons.Paths;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import payloadBuilder.TestimonialPayload;

import static io.restassured.RestAssured.given;

public class TestimonialRequestBuilder {

    public static String testimonialId;

//    public static Response createTestimonial(String token, String title, String content,
//                                             int rating, int isPublic) {
//
//        Response response = TestimonialPayload
//                .createPayload(token, title, content, rating, isPublic)
//                .baseUri(Paths.BASE_URL)
//                .basePath(Paths.BASE_PATH)
//                .when()
//                    .post(Paths.TESTIMONIALS)
//                .then()
//                    .extract().response();
//
//        testimonialId = response.jsonPath().getString("dataId");
//        return response;
//    }
//
//    public static Response updateTestimonial(String token, String id, String title, String content,
//                                             int rating) {
//
//        return TestimonialPayload
//                .updatePayload(token, title, content, rating)
//                .baseUri(Paths.BASE_URL)
//                .basePath(Paths.BASE_PATH)
//                .when()
//                    .put(Paths.TESTIMONIALS + "/" + id)
//                .then()
//                    .extract().response();
//    }
//
//    public static Response deleteTestimonial(String token, String id) {
//        return TestimonialPayload
//                .authOnlyPayload(token)
//                .baseUri(Paths.BASE_URL)
//                .basePath(Paths.BASE_PATH)
//                .when()
//                    .delete(Paths.TESTIMONIALS + "/" + id)
//                .then()
//                    .extract().response();
//    }
//
//    public static Response getCourses(String token, String level, String category) {
//        return TestimonialPayload
//                .authOnlyPayload(token)
//                .baseUri(Paths.BASE_URL)
//                .basePath(Paths.BASE_PATH)
//                .queryParam("level", level)
//                .queryParam("category", category)
//                .when()
//                    .get(Paths.COURSES)
//                .then()
//                    .extract().response();
//    }
public static Response createTestimonial(String token, String title,
                                         String content, int rating,
                                         int isPublic) {
    RestAssured.baseURI = Paths.BASE_URL;

    Response response = given()
            .basePath(Paths.BASE_PATH)
            .header("Authorization", "Bearer " + token)
            .contentType(ContentType.JSON)
            .body(TestimonialPayload.createPayload(title, content, rating, isPublic))
                .when()
            .post(Paths.TESTIMONIALS)
                .then()
            .extract().response();

    testimonialId = response.jsonPath().getString("data.Id");
    return response;
}

    public static Response updateTestimonial(String token, String id,
                                             String title, String content,
                                             int rating) {
        RestAssured.baseURI = Paths.BASE_URL;

        return given()
                .basePath(Paths.BASE_PATH)
                .header("Authorization", "Bearer " + token)
                .contentType(ContentType.JSON)
                .body(TestimonialPayload.updatePayload(title, content, rating))
                    .when()
                .put(Paths.TESTIMONIALS + "/" + id)
                    .then()
                .extract().response();
    }

    public static Response deleteTestimonial(String token, String id) {
        RestAssured.baseURI = Paths.BASE_URL;

        return given()
                .basePath(Paths.BASE_PATH)
                .header("Authorization", "Bearer " + token)
                    .when()
                .delete(Paths.TESTIMONIALS + "/" + id)
                    .then()
                .extract().response();
    }

    public static Response getCourses(String token, String level,
                                      String category) {
        RestAssured.baseURI = Paths.BASE_URL;

        return given()
                .basePath(Paths.BASE_PATH)
                .header("Authorization", "Bearer " + token)
                .queryParam("level", level)
                .queryParam("category", category)
                    .when()
                .get(Paths.COURSES)
                    .then()
                .extract().response();
    }
}
