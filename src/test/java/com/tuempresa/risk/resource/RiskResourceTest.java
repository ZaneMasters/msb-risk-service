package com.tuempresa.risk.resource;

import io.quarkus.test.junit.QuarkusTest;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

@QuarkusTest
class RiskResourceTest {

    @Test
    void testGetScoreEndpointSuccess() {
        given()
          .when().get("/api/v1/risks/123456789/score")
          .then()
             .statusCode(200)
             .body("cedula", equalTo("123456789"))
             .body("score", is(both(greaterThanOrEqualTo(0)).and(lessThanOrEqualTo(100))));
    }

    @Test
    void testGetScoreEndpointInvalidCedula() {
        given()
          .when().get("/api/v1/risks/123abc/score") // Letras no permitidas
          .then()
             .statusCode(400); // Hibernate Validator debe devolver 400 Bad Request
    }

    @Test
    void testGetDebtsEndpointSuccess() {
        given()
          .when().get("/api/v1/risks/987654321/debts")
          .then()
             .statusCode(200)
             .body("cedula", equalTo("987654321"))
             .body("debts.size()", greaterThanOrEqualTo(1));
    }
    
    @Test
    void testGetDebtsEndpointInvalidCedula() {
        given()
          .when().get("/api/v1/risks/987654xyz/debts")
          .then()
             .statusCode(400);
    }
}
