package praktikum;

import io.qameta.allure.Feature;
import io.restassured.response.Response;
import org.junit.Test;
import praktikum.model.OrderRequest;

import java.util.Collections;
import java.util.List;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.emptyString;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.not;
import static org.hamcrest.Matchers.notNullValue;

@Feature("Order creation")
public class OrderCreationTest extends BaseApiTest {

    @Test
    public void authorizedUserCanCreateOrderWithIngredients() {
        createAndRememberUser();

        List<String> ingredientIds =
                getValidIngredientIds();

        Response response =
                orderClient.createOrder(
                        accessToken,
                        new OrderRequest(ingredientIds)
                );

        response.then()
                .statusCode(200)
                .body("success", equalTo(true))
                .body("name", not(emptyString()))
                .body("order.number", notNullValue());
    }

    @Test
    public void unauthorizedUserCanCreateGuestOrderWithIngredients() {
        List<String> ingredientIds =
                getValidIngredientIds();

        Response response =
                orderClient.createOrderWithoutAuthorization(
                        new OrderRequest(ingredientIds)
                );

        response.then()
                .statusCode(200)
                .body("success", equalTo(true))
                .body("name", not(emptyString()))
                .body("order.number", notNullValue());
    }

    @Test
    public void orderCannotBeCreatedWithoutIngredients() {
        createAndRememberUser();

        Response response =
                orderClient.createOrder(
                        accessToken,
                        new OrderRequest(
                                Collections.emptyList()
                        )
                );

        response.then()
                .statusCode(400)
                .body("success", equalTo(false))
                .body(
                        "message",
                        equalTo(
                                "Ingredient ids must be provided"
                        )
                );
    }

    @Test
    public void orderCannotBeCreatedWithInvalidIngredientHash() {
        createAndRememberUser();

        Response response =
                orderClient.createOrder(
                        accessToken,
                        new OrderRequest(
                                Collections.singletonList(
                                        "invalid-ingredient-hash"
                                )
                        )
                );

        response.then()
                .statusCode(500);

        assertThat(
                "Тело ответа должно существовать",
                response.getBody().asString(),
                notNullValue()
        );
    }
}