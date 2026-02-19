package Users;

import io.restassured.response.Response;
import org.junit.jupiter.api.Test;
import org.serveRest.client.UserClient;
import org.serveRest.data.factory.UserDataFactory;
import org.serveRest.model.UserRequest;
import org.serveRest.model.UserResponse;
import static io.restassured.module.jsv.JsonSchemaValidator.*;
import static org.hamcrest.Matchers.*;

public class UpdateUserTest {

    UserClient userClient = new UserClient();

    @Test
    public void testUpdateUser() {
        UserResponse userAlreadyCreated = UserDataFactory.userAlredyCreatedWithId();
        UserRequest newUserDetails = UserDataFactory.newUserAdminValid();
        userClient.updateUser(newUserDetails, userAlreadyCreated.getIdUser())
                .then()
                .statusCode(200)
                .body(notNullValue())
                .time(lessThan(3000L))
                .body("message", equalTo("Registro alterado com sucesso"))
                ;
        userClient.deleteUsers(userAlreadyCreated.getIdUser());

    }

    @Test
    public void testUpdateUserValidatedSchema() {
        UserResponse userAlreadyCreated = UserDataFactory.userAlredyCreatedWithId();
        UserRequest newUserDetails = UserDataFactory.newUserAdminValid();
        userClient.updateUser(newUserDetails, userAlreadyCreated.getIdUser())
                .then()
                .body(matchesJsonSchemaInClasspath("schemas/users/update_user.json"));
        ;
        userClient.deleteUsers(userAlreadyCreated.getIdUser());
    }

    @Test
    public void testFailUpdateUserWithoutPasssingName() {
        UserResponse userAlreadyCreated = UserDataFactory.userAlredyCreatedWithId();
        UserRequest newUserDetails = UserDataFactory.userWithNoName();
        userClient.updateUser(newUserDetails, userAlreadyCreated.getIdUser())
                .then()
                .statusCode(400)
                .body(notNullValue())
                .body("nome", equalTo("nome deve ser uma string"))
        ;
        userClient.deleteUsers(userAlreadyCreated.getIdUser());
    }

    @Test
    public void testFailUpdateUserWithoutPassingEmail() {
        UserResponse userAlreadyCreated = UserDataFactory.userAlredyCreatedWithId();
        UserRequest newUserDetails = UserDataFactory.userWithNoEmail();
        userClient.updateUser(newUserDetails, userAlreadyCreated.getIdUser())
                .then()
                .statusCode(400)
                .body(notNullValue())
                .body("email", equalTo("email deve ser uma string"))
        ;
        userClient.deleteUsers(userAlreadyCreated.getIdUser());
    }

    @Test
    public void testFailUpdateUserWithoutPassingPassword () {
        UserResponse userAlreadyCreated = UserDataFactory.userAlredyCreatedWithId();
        UserRequest newUserDetails = UserDataFactory.userWithNoPassword();
        userClient.updateUser(newUserDetails, userAlreadyCreated.getIdUser())
                .then()
                .statusCode(400)
                .body(notNullValue())
                .body("password", equalTo("password deve ser uma string"))
        ;
        userClient.deleteUsers(userAlreadyCreated.getIdUser());
    }

    @Test
    public void testFailUpdateUserPassingInvalidIdUser() {
        UserRequest newUserDetails = UserDataFactory.newUserValid();
        String idDataFaker= UserDataFactory.fakeIdUser();
        Response response =  userClient.updateUser(newUserDetails, idDataFaker)
                .then()
                .statusCode(201)
                .body(notNullValue())
                .body("message", equalTo("Cadastro realizado com sucesso"))
               .extract().response();
        ;
        userClient.deleteUsers(response.path("_id"));
    }






}
