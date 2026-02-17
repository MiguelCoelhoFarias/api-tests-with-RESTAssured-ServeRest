package org.serveRest.data.factory;

import net.datafaker.Faker;
import org.serveRest.client.LoginClient;
import org.serveRest.model.LoginRequest;
import org.serveRest.utils.DataEnv;

public class LoginDataFactory {

    static Faker faker = new Faker();
    static DataEnv data = new DataEnv();
    static LoginClient loginClient = new LoginClient();

    public static LoginRequest userDefault() {
        LoginRequest loginRequest = new LoginRequest();
        loginRequest.setEmail(data.getDotEnvEmail());
        loginRequest.setPassword(data.getDotEnvPassword());
        return loginRequest;
    }

    public static LoginRequest userWithWrongPassword() {
        LoginRequest loginRequest = new LoginRequest();
        loginRequest.setEmail(data.getDotEnvEmail());
        loginRequest.setPassword(faker.internet().password());
        return loginRequest;
    }

    public static LoginRequest userWithWrongEmail() {
        LoginRequest loginRequest = new LoginRequest();
        loginRequest.setEmail(faker.internet().emailAddress());
        loginRequest.setPassword(data.getDotEnvPassword());
        return loginRequest;
    }

    public static LoginRequest userWithNullEmail() {
        LoginRequest loginRequest = new LoginRequest();
        loginRequest.setEmail(null);
        loginRequest.setPassword(data.getDotEnvPassword());
        return loginRequest;
    }

    public static LoginRequest userWithNullPassword() {
        LoginRequest loginRequest = new LoginRequest();
        loginRequest.setEmail(data.getDotEnvEmail());
        loginRequest.setPassword(null);
        return loginRequest;
    }

}
