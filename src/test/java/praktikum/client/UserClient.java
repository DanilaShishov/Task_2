package praktikum.client;

import io.qameta.allure.Step;
import io.restassured.response.Response;
import praktikum.config.ApiSpecifications;
import praktikum.model.User;
import praktikum.model.UserCredentials;

import static io.restassured.RestAssured.given;
import static praktikum.config.Endpoints.LOGIN;
import static praktikum.config.Endpoints.REGISTER;
import static praktikum.config.Endpoints.USER;

public class UserClient {

    @Step("Create user")
    public Response createUser(User user) {
        return given()
                .spec(ApiSpecifications.requestSpecification())
                .body(user.toMap())
                .when()
                .post(REGISTER);
    }

    @Step("Log in user")
    public Response login(
            UserCredentials credentials
    ) {
        return given()
                .spec(ApiSpecifications.requestSpecification())
                .body(credentials.toMap())
                .when()
                .post(LOGIN);
    }

    @Step("Update authorized user")
    public Response updateUser(
            String accessToken,
            User updatedFields
    ) {
        return given()
                .spec(ApiSpecifications.requestSpecification())
                .header("Authorization", accessToken)
                .body(updatedFields.toMap())
                .when()
                .patch(USER);
    }

    @Step("Update user without authorization")
    public Response updateUserWithoutAuthorization(
            User updatedFields
    ) {
        return given()
                .spec(ApiSpecifications.requestSpecification())
                .body(updatedFields.toMap())
                .when()
                .patch(USER);
    }

    @Step("Delete test user")
    public Response deleteUser(String accessToken) {
        return given()
                .spec(ApiSpecifications.requestSpecification())
                .header("Authorization", accessToken)
                .when()
                .delete(USER);
    }
}