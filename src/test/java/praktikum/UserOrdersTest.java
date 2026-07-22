package praktikum;

import io.qameta.allure.Feature;
import io.restassured.response.Response;
import org.junit.Test;
import praktikum.model.OrderRequest;

import java.util.List;

import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.greaterThanOrEqualTo;
import static org.hamcrest.Matchers.hasSize;
import static org.hamcrest.Matchers.notNullValue;

@Feature("User orders")
public class UserOrdersTest extends BaseApiTest {

    @Test
    public void authorizedUserCanGetOwnOrders() {
        createAndRememberUser();

        List<String> ingredientIds =
                getValidIngredientIds();

        orderClient.createOrder(
                        accessToken,
                        new OrderRequest(ingredientIds)
                )
                .then()
                .statusCode(200)
                .body("success", equalTo(true));

        Response response =
                orderClient.getUserOrders(accessToken);

        response.then()
                .statusCode(200)
                .body("success", equalTo(true))
                .body("orders", notNullValue())
                .body("orders", hasSize(greaterThanOrEqualTo(1)))
                .body(
                        "total",
                        greaterThanOrEqualTo(1)
                )
                .body(
                        "totalToday",
                        greaterThanOrEqualTo(1)
                );
    }

    @Test
    public void unauthorizedUserCannotGetUserOrders() {
        Response response =
                orderClient
                        .getUserOrdersWithoutAuthorization();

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