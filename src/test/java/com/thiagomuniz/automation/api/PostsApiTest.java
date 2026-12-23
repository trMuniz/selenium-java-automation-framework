package com.thiagomuniz.automation.api;

import com.thiagomuniz.automation.config.Config;
import io.restassured.RestAssured;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.greaterThan;
import static org.hamcrest.Matchers.notNullValue;

/**
 * API tests against JSONPlaceholder, a free fake REST API for testing.
 * These run without a browser and validate status codes and payload shape.
 */
@DisplayName("Posts API")
class PostsApiTest {

    @BeforeAll
    static void setUp() {
        RestAssured.baseURI = Config.API_BASE_URL;
    }

    @Test
    @DisplayName("GET /posts returns 100 posts")
    void getAllPosts() {
        given()
        .when()
            .get("/posts")
        .then()
            .statusCode(200)
            .body("size()", equalTo(100));
    }

    @Test
    @DisplayName("GET /posts/1 returns the expected post")
    void getSinglePost() {
        given()
        .when()
            .get("/posts/1")
        .then()
            .statusCode(200)
            .body("id", equalTo(1))
            .body("userId", equalTo(1))
            .body("title", notNullValue())
            .body("body", notNullValue());
    }

    @Test
    @DisplayName("GET /posts?userId=1 filters posts by user")
    void getPostsByUser() {
        given()
            .queryParam("userId", 1)
        .when()
            .get("/posts")
        .then()
            .statusCode(200)
            .body("size()", greaterThan(0))
            .body("userId", org.hamcrest.Matchers.everyItem(equalTo(1)));
    }

    @Test
    @DisplayName("POST /posts creates a post and echoes the payload")
    void createPost() {
        given()
            .contentType("application/json")
            .body("""
                    {
                      "title": "QA automation portfolio",
                      "body": "Created by an automated REST-assured test",
                      "userId": 1
                    }
                    """)
        .when()
            .post("/posts")
        .then()
            .statusCode(201)
            .body("title", equalTo("QA automation portfolio"))
            .body("userId", equalTo(1))
            .body("id", notNullValue());
    }

    @Test
    @DisplayName("GET /posts/9999 returns 404")
    void getMissingPostReturns404() {
        given()
        .when()
            .get("/posts/9999")
        .then()
            .statusCode(404);
    }
}
