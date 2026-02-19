package org.serveRest.client;

import io.restassured.response.Response;
import org.serveRest.model.UserRequest;
import org.serveRest.model.UserResponse;

import static io.restassured.RestAssured.*;

public class UserClient extends BaseClient {

    final String USER = "/usuarios";
    final String USERWITHID = "/usuarios/{_id}";

    public Response getUsers() {
        return
                given()
                        .spec(super.set())
                        .when()
                        .get(USER)
                ;
    }

    public Response getById(String userId) {
        return
                given()
                        .spec(super.set())
                        .pathParams("_id", userId)
                        .when()
                        .get(USERWITHID)
                        ;
    }

    public Response postUsers(UserRequest userRequest) {
        return
                given()
                        .spec(super.set())
                        .body(userRequest)
                        .when()
                        .post(USER)
                ;
    }


    public Response updateUser(UserRequest user, String userId) {
        return
                given()
                        .spec(super.set())
                        .pathParams("_id", userId)
                        .body(user)
                        .when()
                        .put(USERWITHID)
                ;
    }

    public Response deleteUsers(String userId) {
        return
                given()
                        .spec(super.set())
                        .pathParams("_id", userId)
                        .when()
                        .delete(USERWITHID)
                ;
    }
}
