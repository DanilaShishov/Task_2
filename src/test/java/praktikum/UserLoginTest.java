package praktikum;

import io.qameta.allure.Feature;
import io.restassured.response.Response;
import org.junit.Test;
import praktikum.generator.UserGenerator;
import praktikum.model.User;
import praktikum.model.UserCredentials;

import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.not;
import static org.hamcrest.Matchers.emptyString;

@Feature("User login")
public class UserLoginTest extends BaseApiTest {

    @Test
    public void existingUserCanLogIn() {
        User user = createAndRememberUser();

        Response response =
                userClient.login(
                        UserCredentials.from(user)
                );

        response.then()
                .statusCode(200)
                .body("success", equalTo(true))
                .body("user.email", equalTo(user.getEmail()))
                .body("user.name", equalTo(user.getName()))
                .body("accessToken", not(emptyString()))
                .body("refreshToken", not(emptyString()));
    }

    @Test
    public void userCannotLogInWithInvalidCredentials() {
        createAndRememberUser();

        User invalidUser =
                UserGenerator.uniqueUser();

        UserCredentials invalidCredentials =
                new UserCredentials(
                        invalidUser.getEmail(),
                        "IncorrectPassword!"
                );

        Response response =
                userClient.login(invalidCredentials);

        response.then()
                .statusCode(401)
                .body("success", equalTo(false))
                .body(
                        "message",
                        equalTo(
                                "email or password are incorrect"
                        )
                );
    }
}