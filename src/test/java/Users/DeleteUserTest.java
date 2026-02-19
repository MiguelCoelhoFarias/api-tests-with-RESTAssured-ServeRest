package Users;

import org.junit.jupiter.api.Test;
import org.serveRest.client.UserClient;
import org.serveRest.data.factory.UserDataFactory;
import org.serveRest.model.UserResponse;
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
    public void testFailDeleteUserPassingInvalidId() {

    }
}
