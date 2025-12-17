package org.ram;

import io.quarkus.test.junit.QuarkusTest;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.notNullValue;

@QuarkusTest
public class EnvResourceTest {

    @Test
    void testEnvEndpoint() {
        given()
                .when().get("/env")
                .then()
                .statusCode(200)
                .body(notNullValue());
    }
}
