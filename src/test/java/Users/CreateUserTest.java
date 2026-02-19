package Users;

import io.restassured.response.Response;
import org.junit.jupiter.api.Test;
import org.serveRest.client.UserClient;
import org.serveRest.data.factory.UserDataFactory;
import org.serveRest.model.UserRequest;

import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.Matchers.*;

public class CreateUserTest {

    UserClient userClient = new UserClient();

    @Test
    public void testCreteUser() {
        UserRequest userRequest = UserDataFactory.newUserAdminValid();
        Response response = userClient.postUsers(userRequest)
                .then()
                .statusCode(201)
                .body("message", equalTo("Cadastro realizado com sucesso"))
                .body("_id", notNullValue())
                .log().all()
                .extract().response();

        ;
        userClient.deleteUsers(response.path("_id"));
    }

    @Test
    public void testCreateUservalidateSchema() {
        UserRequest userRequest = UserDataFactory.newUserAdminValid();
        Response response = userClient.postUsers(userRequest)
                .then()
                .body(matchesJsonSchemaInClasspath("schemas/users/create_user.json"))
                .extract().response();
        ;
        userClient.deleteUsers(response.path("_id"));
    }

    @Test
    public void testFailToTryCreateUserWithNoName() {
        UserRequest userRequest = UserDataFactory.userWithNoName();

    }
}
