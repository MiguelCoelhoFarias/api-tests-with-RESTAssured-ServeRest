package org.serveRest.client;

import io.restassured.response.Response;
import org.serveRest.model.LoginRequest;

import static io.restassured.RestAssured.*;


public class LoginClient extends BaseClient{

    final String LOGIN = "/login";

    public Response login(LoginRequest loginRequest) {
        return
                given()
                        .spec(super.set())
                        .body(loginRequest)
                        .when()
                        .post(LOGIN);
    }
}
