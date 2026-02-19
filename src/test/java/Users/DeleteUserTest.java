package Users;

import org.junit.jupiter.api.Test;
import org.serveRest.client.UserClient;
import org.serveRest.data.factory.UserDataFactory;
import org.serveRest.model.UserResponse;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.Matchers.*;

public class DeleteUserTest {

    UserClient userClient = new UserClient();


    @Test
    public void testDeleteUser() {
        UserResponse userRequest = UserDataFactory.userAlredyCreatedWithId();
        userClient.deleteUsers(userRequest.getIdUser())
                .then()
                .statusCode(200)
                .time(lessThan(3000L))
                .body(notNullValue())
                .body("message", equalTo("Registro excluído com sucesso"))
        ;
    }

    @Test
    public void testValidatedSchema() {
        UserResponse userRequest = UserDataFactory.userAlredyCreatedWithId();
        userClient.deleteUsers(userRequest.getIdUser())
                .then()
                .statusCode(200)
                .body(matchesJsonSchemaInClasspath("schemas/users/delete_user.json"))
        ;
    }

    @Test
    public void testFailDeleteUserPassingInvalidId() {
        String invalidId = UserDataFactory.fakeIdUser();
        userClient.deleteUsers(invalidId)
                .then()
                .statusCode(404)
                // aqui deveria ser 404, mas ta dando 200 mesmo sem encontrar nenhum registro
                .body("message", equalTo("Nenhum registro excluído "));
                ;
    }
}
