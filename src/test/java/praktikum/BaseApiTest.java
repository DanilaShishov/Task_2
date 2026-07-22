package praktikum;

import io.qameta.allure.Step;
import io.restassured.response.Response;
import org.junit.After;
import org.junit.Before;
import praktikum.client.OrderClient;
import praktikum.client.UserClient;
import praktikum.generator.UserGenerator;
import praktikum.model.User;

import java.util.Arrays;
import java.util.List;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.greaterThanOrEqualTo;
import static org.hamcrest.Matchers.notNullValue;

public abstract class BaseApiTest {

    protected UserClient userClient;
    protected OrderClient orderClient;

    protected String accessToken;

    @Before
    public void setUpClients() {
        userClient = new UserClient();
        orderClient = new OrderClient();
    }

    @After
    public void deleteCreatedUser() {
        if (accessToken != null &&
                !accessToken.isBlank()) {

            userClient.deleteUser(accessToken);
        }
    }

    @Step("Create unique test user")
    protected User createAndRememberUser() {
        User user = UserGenerator.uniqueUser();

        Response response =
                userClient.createUser(user);

        response.then()
                .statusCode(200)
                .body("success", equalTo(true))
                .body("accessToken", notNullValue());

        accessToken =
                response.path("accessToken");

        return user;
    }

    @Step("Remember access token")
    protected void rememberToken(Response response) {
        String responseToken =
                response.path("accessToken");

        if (responseToken != null &&
                !responseToken.isBlank()) {

            accessToken = responseToken;
        }
    }

    @Step("Get valid ingredient hashes")
    protected List<String> getValidIngredientIds() {
        Response response =
                orderClient.getIngredients();

        response.then()
                .statusCode(200)
                .body("success", equalTo(true))
                .body("data", notNullValue());

        List<String> ingredientIds =
                response.jsonPath()
                        .getList("data._id");

        assertThat(
                " ответе должно быть минимум два ингредиента",
                ingredientIds.size(),
                greaterThanOrEqualTo(2)
        );

        return Arrays.asList(
                ingredientIds.get(0),
                ingredientIds.get(1)
        );
    }
}