package com.example.FunctionalTesting.steps;

import io.restassured.http.ContentType;
import org.springframework.boot.web.server.context.WebServerInitializedEvent;
import org.springframework.context.ApplicationListener;
import org.springframework.stereotype.Component;

import static io.restassured.RestAssured.given;

@Component
public class ClientDetailsServiceSteps implements ApplicationListener<WebServerInitializedEvent> {

    private int servicePort;

    public String getClient(long clientId) {
        return given().port(servicePort)
                .when().get("/client/" + clientId)
                .then().statusCode(200)
                .contentType(ContentType.JSON)
                .extract().asString();
    }

    public void saveClientDetails(long clientId, String body) {
        given().port(servicePort)
                .body(body).contentType(ContentType.JSON)
                .when().post("/client/" + clientId + "/details")
                .then().statusCode(200);
    }

    public String getClientDetails(long clientId) {
        return given().port(servicePort)
                .when().get("/client/" + clientId + "/details")
                .then().statusCode(200)
                .contentType(ContentType.JSON)
                .extract().asString();
    }

    public String updateClientDetails(long clientId, String body) {
        return given().port(servicePort)
                .body(body).contentType(ContentType.JSON)
                .when().put("/client/" + clientId + "/details")
                .then().statusCode(200)
                .contentType(ContentType.JSON)
                .extract().asString();
    }

    public void deleteClientDetails(long clientId) {
        given().port(servicePort)
                .when().delete("/client/" + clientId + "/details")
                .then().statusCode(200);
    }

    public void expectClientDetailsNotFound(long clientId) {
        given().port(servicePort)
                .when().get("/client/" + clientId + "/details")
                .then().statusCode(404);
    }

    public String getClientContact(long clientId) {
        return given().port(servicePort)
                .when().get("/client/" + clientId + "/contact")
                .then().statusCode(200)
                .contentType(ContentType.JSON)
                .extract().asString();
    }

    @Override
    public void onApplicationEvent(WebServerInitializedEvent webServerInitializedEvent) {
        this.servicePort = webServerInitializedEvent.getWebServer().getPort();
    }
}