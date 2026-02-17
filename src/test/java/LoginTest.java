import org.junit.jupiter.api.Test;
import org.serveRest.client.LoginClient;
import org.serveRest.data.factory.LoginDataFactory;
import org.serveRest.model.LoginRequest;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.Matchers.*;

public class LoginTest {

    LoginClient loginClient = new LoginClient();
    LoginRequest loginRequest = new LoginRequest();

    @Test
    public void testLoginWithUserDefault() {
        loginRequest = LoginDataFactory.userDefault();
        loginClient.login(loginRequest)
                .then()
                .statusCode(200)
                .body("authorization", notNullValue())
                .body("message", equalTo("Login realizado com sucesso"))
                .time(lessThan(3000L))
                ;
    }

    @Test
    public void testSchemaLoginValidation() {
        loginRequest = LoginDataFactory.userDefault();
        loginClient.login(loginRequest)
                .then()
                .statusCode(200)
                .body(matchesJsonSchemaInClasspath("schemas/login_user.json"))
                ;
    }

    @Test
    public void testLoginWithWrongEmail() {
        loginRequest = LoginDataFactory.userWithWrongEmail();
        loginClient.login(loginRequest)
                .then()
                .statusCode(401)
                .time(lessThan(3000L))
                .body("message", equalTo("Email e/ou senha inválidos"))
                .body("authorization", nullValue())
        ;
    }

    @Test
    public void testLoginWithWrongPassword() {
        loginRequest = LoginDataFactory.userWithWrongPassword();
        loginClient.login(loginRequest)
                .then()
                .statusCode(401)
                .time(lessThan(3000L))
                .body("message", equalTo("Email e/ou senha inválidos"))
                .body("authorization", nullValue())
                ;
    }

    @Test
    public void testLoginNotSendEmail() {
        loginRequest = LoginDataFactory.userWithNullEmail();
        loginClient.login(loginRequest)
                .then()
                .statusCode(400)
                .body("email", equalTo("email deve ser uma string"))
                .body("authorization", nullValue())
                ;
    }

    @Test
    public void testLoginNotSendPassword() {
        loginRequest = LoginDataFactory.userWithNullPassword();
        loginClient.login(loginRequest)
                .then()
                .statusCode(400)
                .body("password", equalTo("password deve ser uma string"))
                .body("authorization", nullValue())
                ;
    }



}
