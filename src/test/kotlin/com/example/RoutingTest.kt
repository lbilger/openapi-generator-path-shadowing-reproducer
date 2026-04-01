package com.example

import io.quarkus.test.junit.QuarkusTest
import io.restassured.RestAssured.given
import org.hamcrest.Matchers.equalTo
import org.junit.jupiter.api.Test

/**
 * Demonstrates that openapi-generator 7.21.0 breaks JAX-RS routing when
 * routes from different API tags share a path prefix.
 *
 * "tag-one" owns /foo/bar/one and /foo/bar/two.
 * "tag-two" owns /foo/bar/three and /baz/bar/four.
 *
 * In 7.20.0 both interfaces get @Path("/") and all method paths are absolute — works fine.
 * In 7.21.0 TagOneApi gets @Path("/foo/bar") which causes RESTEasy to intercept
 * requests to /foo/bar/three (belonging to TagTwoApi), returning 404.
 *
 * Run with working version:   mvn test -Pv7.20.0
 * Run with broken version:    mvn test -Pv7.21.0
 */
@QuarkusTest
class RoutingTest {

    @Test
    fun `GET one returns 200`() {
        given()
            .`when`().get("/foo/bar/one")
            .then()
            .statusCode(200)
            .body( equalTo("one"))
    }

    @Test
    fun `GET two returns 200`() {
        given()
            .`when`().get("/foo/bar/two")
            .then()
            .statusCode(200)
            .body( equalTo("two"))
    }

    @Test
    fun `GET three returns 200 - fails with 7_21_0 due to path prefix shadowing`() {
        given()
            .`when`().get("/foo/bar/three")
            .then()
            .statusCode(200)
            .body( equalTo("three"))
    }

    @Test
    fun `GET four returns 200`() {
        given()
            .`when`().get("/baz/bar/four")
            .then()
            .statusCode(200)
            .body( equalTo("four"))
    }
}
