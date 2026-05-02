package api.tests;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class ReqresApiTest {

    private static final String API_KEY = "free_user_3D5NWkZKr7SFYIuQmVeEM5PUNWo";

    @BeforeAll
    public static void setup() {
        RestAssured.baseURI = "https://reqres.in/api";
    }

    @Test
    public void getSingleUserTest() {
        given()
                .header("x-api-key", API_KEY)
                .log().all()
                .when()
                .get("/users/2")
                .then()
                .log().all()
                .statusCode(200)
                .time(lessThan(2000L))
                .body("data.id", equalTo(2))
                .body("data.first_name", equalTo("Janet"));
    }

    @Test
    public void createUserPostTest() {
        String requestBody = "{\n" +
                "    \"name\": \"Lütfü\",\n" +
                "    \"job\": \"Engineer\"\n" +
                "}";

        given()
                .header("x-api-key", API_KEY)
                .log().all()
                .contentType(ContentType.JSON)
                .body(requestBody)
                .when()
                .post("/users")
                .then()
                .log().all()
                .statusCode(201)
                .time(lessThan(2000L))
                .body("name", equalTo("Lütfü"))
                .body("job", equalTo("Engineer"))
                .body("id", notNullValue());
    }
}