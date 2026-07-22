package praktikum;

import io.qameta.allure.Feature;
import io.restassured.response.Response;
import org.junit.Test;
import praktikum.generator.UserGenerator;
import praktikum.model.User;

import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.not;
import static org.hamcrest.Matchers.notNullValue;
import static org.hamcrest.Matchers.emptyString;

@Feature("User registration")
public class UserRegistrationTest extends BaseApiTest {

    @Test
    public void uniqueUserCanBeCreated() {
        User user = UserGenerator.uniqueUser();

        Response response =
                userClient.createUser(user);

        rememberToken(response);

        response.then()
                .statusCode(200)
                .body("success", equalTo(true))
                .body("user.email", equalTo(user.getEmail()))
                .body("user.name", equalTo(user.getName()))
                .body("accessToken", not(emptyString()))
                .body("refreshToken", not(emptyString()));
    }

    @Test
    public void existingUserCannotBeCreatedTwice() {
        User user = createAndRememberUser();

        Response response =
                userClient.createUser(user);

        response.then()
                .statusCode(403)
                .body("success", equalTo(false))
                .body(
                        "message",
                        equalTo("User already exists")
                );
    }

    @Test
    public void userCannotBeCreatedWithoutEmail() {
        User validUser = UserGenerator.uniqueUser();

        User userWithoutEmail = new User(
                null,
                validUser.getPassword(),
                validUser.getName()
        );

        Response response =
                userClient.createUser(userWithoutEmail);

        rememberToken(response);

        response.then()
                .statusCode(403)
                .body("success", equalTo(false))
                .body(
                        "message",
                        equalTo(
                                "Email, password and name are required fields"
                        )
                );
    }

    @Test
    public void userCannotBeCreatedWithoutPassword() {
        User validUser = UserGenerator.uniqueUser();

        User userWithoutPassword = new User(
                validUser.getEmail(),
                null,
                validUser.getName()
        );

        Response response =
                userClient.createUser(userWithoutPassword);

        rememberToken(response);

        response.then()
                .statusCode(403)
                .body("success", equalTo(false))
                .body(
                        "message",
                        equalTo(
                                "Email, password and name are required fields"
                        )
                );
    }

    @Test
    public void userCannotBeCreatedWithoutName() {
        User validUser = UserGenerator.uniqueUser();

        User userWithoutName = new User(
                validUser.getEmail(),
                validUser.getPassword(),
                null
        );

        Response response =
                userClient.createUser(userWithoutName);

        rememberToken(response);

        response.then()
                .statusCode(403)
                .body("success", equalTo(false))
                .body(
                        "message",
                        equalTo(
                                "Email, password and name are required fields"
                        )
                );
    }
}