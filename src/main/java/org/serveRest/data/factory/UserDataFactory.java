package org.serveRest.data.factory;

import net.datafaker.Faker;
import org.serveRest.model.UserRequest;
import java.util.Random;

public class UserDataFactory {

    static Faker faker = new Faker();


    public static UserRequest newUserValid() {
        boolean randomBoolean = new Random().nextBoolean();
        UserRequest userRequest = new UserRequest();
        userRequest.setEmail(faker.internet().emailAddress());
        userRequest.setName(faker.name().fullName());
        userRequest.setPassword(faker.internet().password());
        userRequest.setAdmin(randomBoolean);
        return userRequest;
    }

    public static UserRequest newUserAdmin() {
        UserRequest userRequest = new UserRequest();
        userRequest.setEmail(faker.internet().emailAddress());
        userRequest.setName(faker.name().fullName());
        userRequest.setPassword(faker.internet().password());
        userRequest.setAdmin(true);
        return userRequest;
    }

    public static UserRequest userWithNoEmail() {
        UserRequest userRequest = new UserRequest();

        return userRequest;

    }
}
