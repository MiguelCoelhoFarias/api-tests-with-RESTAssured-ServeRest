package org.serveRest.data.factory;

import net.datafaker.Faker;
import org.serveRest.client.UserClient;
import org.serveRest.model.UserRequest;
import org.serveRest.model.UserResponse;

import java.util.Random;

public class UserDataFactory {

    static Faker faker = new Faker();
    static UserClient userClient = new UserClient();

    public static UserRequest newUserValid() {
        boolean randomBoolean = new Random().nextBoolean();
        UserRequest userRequest = new UserRequest();
        userRequest.setEmail(faker.internet().emailAddress());
        userRequest.setNome(faker.name().fullName());
        userRequest.setPassword(faker.internet().password());
        userRequest.setAdministrador(String.valueOf(randomBoolean));
        return userRequest;
    }

    public static UserRequest newUserAdminValid() {
        UserRequest userRequest = new UserRequest();
        userRequest.setEmail(faker.internet().emailAddress());
        userRequest.setNome(faker.name().fullName());
        userRequest.setPassword(faker.internet().password());
        userRequest.setAdministrador(String.valueOf(true));
        return userRequest;
    }

    public static UserRequest newUserNotAdminValid() {
        UserRequest userRequest = new UserRequest();
        userRequest.setEmail(faker.internet().emailAddress());
        userRequest.setNome(faker.name().fullName());
        userRequest.setPassword(faker.internet().password());
        userRequest.setAdministrador(String.valueOf(false));
        return userRequest;
    }



    public static UserRequest newUserAdmin() {
        UserRequest userRequest = new UserRequest();
        userRequest.setEmail(faker.internet().emailAddress());
        userRequest.setNome(faker.name().fullName());
        userRequest.setPassword(faker.internet().password());
        userRequest.setAdministrador(String.valueOf(true));
        return userRequest;
    }

    public static UserRequest userWithNoEmail() {
        boolean randomBoolean = new Random().nextBoolean();
        UserRequest userRequest = new UserRequest();
        userRequest.setEmail(null);
        userRequest.setNome(faker.name().fullName());
        userRequest.setPassword(faker.internet().password());
        userRequest.setAdministrador(String.valueOf(randomBoolean));
        return userRequest;
    }

    public static UserRequest userWithNoName() {
        UserRequest userRequest = new UserRequest();
        boolean randomBoolean = new Random().nextBoolean();
        userRequest.setEmail(faker.internet().emailAddress());
        userRequest.setNome(null);
        userRequest.setPassword(faker.internet().password());
        userRequest.setAdministrador(String.valueOf(randomBoolean));
        return userRequest;
    }

    public static UserRequest userWithNoPassword() {
        UserRequest userRequest = new UserRequest();
        boolean randomBoolean = new Random().nextBoolean();
        userRequest.setEmail(faker.internet().emailAddress());
        userRequest.setNome(faker.name().fullName());
        userRequest.setPassword(null);
        userRequest.setAdministrador(String.valueOf(randomBoolean));
        return userRequest;
    }

    public static UserResponse userAlredyCreatedWithId() {
        UserRequest userRequest = UserDataFactory.newUserValid();
        UserResponse userResponse = userClient.postUsers(userRequest)
                 .then()
                 .extract().body().as(UserResponse.class);
        userResponse.setNome(userRequest.getNome());
        userResponse.setPassword(userRequest.getPassword());
        userResponse.setEmail(userRequest.getEmail());
        userResponse.setAdministrador(userRequest.getAdministrador());
        return userResponse;
    }

    public static String fakeIdUser() {
        String fakeDataUser;
        return fakeDataUser = faker.bothify("################", true);
    }
}
