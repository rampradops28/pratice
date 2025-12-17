package org.ram;

import io.quarkus.test.junit.QuarkusTest;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.hasItems;

@QuarkusTest
public class UnsecuredResourceTest {

    @Test
    void testUnsecuredData() {
        given()
                .when().get("/unsecured-data")
                .then()
                .statusCode(200)
                .body("$", hasItems("Apple","Banana","Orange"));
    }

}
