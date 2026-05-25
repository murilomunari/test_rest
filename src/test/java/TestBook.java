import io.restassured.RestAssured;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;

public class TestBook {

    @BeforeAll
    static void setup() {
        RestAssured.baseURI = "https://restful-booker.herokuapp.com/";
    }

    @Test
    public void testGetBooking() {
        given()
                .header("Accept", "*/*")
        .when()
                .get("/booking/")
        .then()
                .statusCode(200)
                .log().all();
    }

    @Test
    public void testGetBookingById() {
        given().
                header("Accept", "*/*")
        .when()
                .get("/booking/1")
        .then()
                .statusCode(200)
                .log().all();
    }
}
