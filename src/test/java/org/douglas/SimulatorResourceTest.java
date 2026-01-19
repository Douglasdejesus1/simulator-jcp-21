package org.douglas;

import io.quarkus.test.junit.QuarkusTest;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.*;

@QuarkusTest
public class SimulatorResourceTest {

    @Test
    public void testGetCategories() {
        given()
            .when().get("/api/simulator/categories")
            .then()
                .statusCode(200)
                .body("size()", is(3));
    }

    @Test
    public void testGetDifficulties() {
        given()
            .when().get("/api/simulator/difficulties")
            .then()
                .statusCode(200)
                .body("size()", is(3));
    }

    @Test
    public void testGetAllQuestions() {
        given()
            .when().get("/api/simulator/questions/all")
            .then()
                .statusCode(200)
                .body("size()", is(20));
    }

    @Test
    public void testCreateSimulator() {
        String requestBody = """
            {
                "numberOfQuestions": 5,
                "category": "Java",
                "difficulty": "Fácil"
            }
            """;

        given()
            .contentType("application/json")
            .body(requestBody)
            .when().post("/api/simulator/create")
            .then()
                .statusCode(200)
                .body("numberOfQuestions", is(5))
                .body("simulatorId", notNullValue())
                .body("questions.size()", is(5));
    }

    @Test
    public void testCreateSimulatorWithInvalidNumberOfQuestions() {
        String requestBody = """
            {
                "numberOfQuestions": 0,
                "category": "Java"
            }
            """;

        given()
            .contentType("application/json")
            .body(requestBody)
            .when().post("/api/simulator/create")
            .then()
                .statusCode(400)
                .body("error", notNullValue());
    }

    @Test
    public void testCompleteSimulatorFlow() {
        // Step 1: Create simulator
        String createRequest = """
            {
                "numberOfQuestions": 3,
                "category": "Java"
            }
            """;

        String response = given()
            .contentType("application/json")
            .body(createRequest)
            .when().post("/api/simulator/create")
            .then()
                .statusCode(200)
                .extract().asString();

        // Extract simulatorId from response (simplified - in real test use JSON parsing)
        String simulatorId = response.substring(
            response.indexOf("\"simulatorId\":\"") + 15,
            response.indexOf("\",", response.indexOf("\"simulatorId\":\""))
        );

        // Step 2: Submit answers
        String submitRequest = String.format("""
            {
                "simulatorId": "%s",
                "answers": {
                    "1": 1,
                    "2": 1,
                    "3": 1
                }
            }
            """, simulatorId);

        given()
            .contentType("application/json")
            .body(submitRequest)
            .when().post("/api/simulator/submit")
            .then()
                .statusCode(200)
                .body("totalQuestions", notNullValue())
                .body("correctAnswers", notNullValue())
                .body("scorePercentage", notNullValue());
    }
}
