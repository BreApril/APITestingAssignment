package requestBuilder;

import commons.Paths;
import io.restassured.response.Response;
import payloadBuilder.TestimonialPayload;

public class TestimonialRequestBuilder {

    public static String testimonialId;

    public static Response createTestimonial(String token, String title, String content,
                                             int rating, int isPublic) {

        Response response = TestimonialPayload
                .createPayload(token, title, content, rating, isPublic)
                .baseUri(Paths.BASE_URL)
                .basePath(Paths.BASE_PATH)
                .when()
                    .post(Paths.TESTIMONIALS)
                .then()
                    .extract().response();

        testimonialId = response.jsonPath().getString("dataId");
        return response;
    }

    public static Response updateTestimonial(String token, String id, String title, String content,
                                             int rating) {

        return TestimonialPayload
                .updatePayload(token, title, content, rating)
                .baseUri(Paths.BASE_URL)
                .basePath(Paths.BASE_PATH)
                .when()
                    .put(Paths.TESTIMONIALS + "/" + id)
                .then()
                    .extract().response();
    }

    public static Response deleteTestimonial(String token, String id) {
        return TestimonialPayload
                .authOnlyPayload(token)
                .baseUri(Paths.BASE_URL)
                .basePath(Paths.BASE_PATH)
                .when()
                    .delete(Paths.TESTIMONIALS + "/" + id)
                .then()
                    .extract().response();
    }

    public static Response getCourses(String token, String level, String category) {
        return TestimonialPayload
                .authOnlyPayload(token)
                .baseUri(Paths.BASE_URL)
                .basePath(Paths.BASE_PATH)
                .queryParam("level", level)
                .queryParam("category", category)
                .when()
                    .get(Paths.COURSES)
                .then()
                    .extract().response();
    }


}
