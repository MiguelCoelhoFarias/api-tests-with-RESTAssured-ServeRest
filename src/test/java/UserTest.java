import io.restassured.path.json.JsonPath;
import org.junit.jupiter.api.Test;
import org.serveRest.client.UserClient;
import org.serveRest.data.factory.UserDataFactory;
import org.serveRest.model.UserRequest;
import org.serveRest.model.UserResponse;

import static org.hamcrest.Matchers.*;

public class UserTest {

    UserClient userClient = new UserClient();


    @Test
    public void getAllUsers() {
        userClient.getUsers()
                .then()
                .statusCode(200)
                .body("quantidade", notNullValue())
                .body("usuarios", notNullValue())
                .time(lessThan(3000L))
                ;
    }

    @Test
    public void creteUser() {
        UserRequest userRequest = UserDataFactory.newUserAdminValid();
        UserResponse userResponse = new UserResponse();
        System.out.println(userRequest);
        userClient.postUsers(userRequest)
                .then()
                .statusCode(201)
                .body("message", equalTo("Cadastro realizado com sucesso"))
                .body("_id", notNullValue())
                .log().all()
               // .statusCode(201)
                ;
    }

    @Test
    public void getUserById() {
        UserResponse userCreated = UserDataFactory.userAlredyCreatedWithId();
        userClient.getById(userCreated.getIdUser())
                        .then()
                                .log().all();
        userClient.deleteUsers(userCreated.getIdUser());
    }
}
