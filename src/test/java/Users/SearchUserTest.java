package Users;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.junit.jupiter.api.Test;
import org.serveRest.client.UserClient;
import org.serveRest.data.factory.UserDataFactory;
import org.serveRest.model.UserRequest;
import org.serveRest.model.UserResponse;
import static io.restassured.module.jsv.JsonSchemaValidator.*;
import static org.hamcrest.Matchers.*;

public class SearchUserTest {

    private static final Log log = LogFactory.getLog(SearchUserTest.class);
    UserClient userClient = new UserClient();


    @Test
    public void testGetAllUsers() {
        userClient.getUsers()
                .then()
                .statusCode(200)
                .body("quantidade", notNullValue())
                .body("usuarios", notNullValue())
                .time(lessThan(3000L))
        ;
    }
    @Test
    public void testGetAllUsersValidateSchema() {
        userClient.getUsers()
                .then()
                .statusCode(200)
                .body(matchesJsonSchemaInClasspath("schemas/users/search_all_users.json"))
        ;
    }

    @Test
    public void testGetUserById() {
        UserResponse userCreated = UserDataFactory.userAlredyCreatedWithId();
        userClient.getById(userCreated.getIdUser())
                .then()
                .statusCode(200)
                .body(notNullValue())
                .time(lessThan(3000L))
                ;
        userClient.deleteUsers(userCreated.getIdUser());
    }

    @Test
    public void testGetUserByIdValidateSchema() {
        UserResponse userCreated = UserDataFactory.userAlredyCreatedWithId();
        userClient.getById(userCreated.getIdUser())
                .then()
                .body(matchesJsonSchemaInClasspath("schemas/users/search_user_by_id.json"))
        ;
        userClient.deleteUsers(userCreated.getIdUser());
    }

    @Test
    public void testFailGetUserWithinvalidId() {
        String invalidId = UserDataFactory.fakeIdUser();
        userClient.getById(invalidId)
                .then()
                .statusCode(404)
                // aqui deveria ser 404, mas ta dando 200 mesmo sem encontrar nenhum registro
                .body("message", equalTo("Usuário não encontrado"))
                .body(notNullValue())
        ;
    }
}
