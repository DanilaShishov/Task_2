package praktikum;

import io.qameta.allure.Feature;
import io.qameta.allure.Step;
import io.restassured.response.Response;
import org.junit.Test;
import praktikum.generator.UserGenerator;
import praktikum.model.User;
import praktikum.model.UserCredentials;

import static org.hamcrest.Matchers.equalTo;

@Feature("User update")
public class UserUpdateTest extends BaseApiTest {

    @Test
    public void emailCanBeChangedWithAuthorization() {
        User user = createAndRememberUser();

        String newEmail =
                UserGenerator.uniqueEmail();

        Response response =
                userClient.updateUser(
                        accessToken,
                        new User(newEmail, null, null)
                );

        response.then()
                .statusCode(200)
                .body("success", equalTo(true))
                .body("user.email", equalTo(newEmail))
                .body("user.name", equalTo(user.getName()));
    }

    @Test
    public void passwordCanBeChangedWithAuthorization() {
        User user = createAndRememberUser();

        String newPassword =
                "NewPassword123!";

        Response updateResponse =
                userClient.updateUser(
                        accessToken,
                        new User(null, newPassword, null)
                );

        updateResponse.then()
                .statusCode(200)
                .body("success", equalTo(true))
                .body(
                        "user.email",
                        equalTo(user.getEmail())
                )
                .body(
                        "user.name",
                        equalTo(user.getName())
                );

        Response loginResponse =
                userClient.login(
                        new UserCredentials(
                                user.getEmail(),
                                newPassword
                        )
                );

        loginResponse.then()
                .statusCode(200)
                .body("success", equalTo(true));
    }

    @Test
    public void nameCanBeChangedWithAuthorization() {
        User user = createAndRememberUser();

        String newName =
                UserGenerator.uniqueName();

        Response response =
                userClient.updateUser(
                        accessToken,
                        new User(null, null, newName)
                );

        response.then()
                .statusCode(200)
                .body("success", equalTo(true))
                .body(
                        "user.email",
                        equalTo(user.getEmail())
                )
                .body("user.name", equalTo(newName));
    }

    @Test
    public void emailCannotBeChangedWithoutAuthorization() {
        createAndRememberUser();

        Response response =
                userClient.updateUserWithoutAuthorization(
                        new User(
                                UserGenerator.uniqueEmail(),
                                null,
                                null
                        )
                );

        assertUnauthorizedResponse(response);
    }

    @Test
    public void passwordCannotBeChangedWithoutAuthorization() {
        createAndRememberUser();

        Response response =
                userClient.updateUserWithoutAuthorization(
                        new User(
                                null,
                                "UnauthorizedPassword123!",
                                null
                        )
                );

        assertUnauthorizedResponse(response);
    }

    @Test
    public void nameCannotBeChangedWithoutAuthorization() {
        createAndRememberUser();

        Response response =
                userClient.updateUserWithoutAuthorization(
                        new User(
                                null,
                                null,
                                UserGenerator.uniqueName()
                        )
                );

        assertUnauthorizedResponse(response);
    }

    @Step("Check unauthorized response")
    private void assertUnauthorizedResponse(
            Response response
    ) {
        response.then()
                .statusCode(401)
                .body("success", equalTo(false))
                .body(
                        "message",
                        equalTo(
                                "You should be authorised"
                        )
                );
    }
}