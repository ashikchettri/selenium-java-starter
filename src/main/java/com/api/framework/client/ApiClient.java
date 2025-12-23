package com.api.framework.client;

import com.api.framework.config.ConfigManager;
import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.LogDetail;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Map;

public class ApiClient {

    private static final Logger logger = LoggerFactory.getLogger(ApiClient.class);
    private final RequestSpecification requestSpec;
    private final ConfigManager config;

    public ApiClient() {
        this.config = ConfigManager.getInstance();
        this.requestSpec = buildRequestSpecification();
    }

    private RequestSpecification buildRequestSpecification() {
        logger.info("Building request specification for environment: {}", config.getEnvironmentName());

        return new RequestSpecBuilder()
                .setBaseUri(config.getBaseUrl())
                .setContentType(ContentType.JSON)
                .setAccept(ContentType.JSON)
                .log(LogDetail.ALL)
                .build();
    }

    public Response get(String endpoint) {
        logger.info("Executing GET request to: {}", endpoint);
        return RestAssured.given()
                .spec(requestSpec)
                .when()
                .get(endpoint)
                .then()
                .log().all()
                .extract().response();
    }

    public Response get(String endpoint, Map<String, ?> queryParams) {
        logger.info("Executing GET request to: {} with params: {}", endpoint, queryParams);
        return RestAssured.given()
                .spec(requestSpec)
                .queryParams(queryParams)
                .when()
                .get(endpoint)
                .then()
                .log().all()
                .extract().response();
    }

    public Response post(String endpoint, Object body) {
        logger.info("Executing POST request to: {}", endpoint);
        return RestAssured.given()
                .spec(requestSpec)
                .body(body)
                .when()
                .post(endpoint)
                .then()
                .log().all()
                .extract().response();
    }

    public Response put(String endpoint, Object body) {
        logger.info("Executing PUT request to: {}", endpoint);
        return RestAssured.given()
                .spec(requestSpec)
                .body(body)
                .when()
                .put(endpoint)
                .then()
                .log().all()
                .extract().response();
    }

    public Response patch(String endpoint, Object body) {
        logger.info("Executing PATCH request to: {}", endpoint);
        return RestAssured.given()
                .spec(requestSpec)
                .body(body)
                .when()
                .patch(endpoint)
                .then()
                .log().all()
                .extract().response();
    }

    public Response delete(String endpoint) {
        logger.info("Executing DELETE request to: {}", endpoint);
        return RestAssured.given()
                .spec(requestSpec)
                .when()
                .delete(endpoint)
                .then()
                .log().all()
                .extract().response();
    }

    public RequestSpecification getRequestSpec() {
        return requestSpec;
    }
}
