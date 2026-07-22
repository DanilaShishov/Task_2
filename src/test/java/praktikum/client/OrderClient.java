package praktikum.client;

import io.qameta.allure.Step;
import io.restassured.response.Response;
import praktikum.config.ApiSpecifications;
import praktikum.model.OrderRequest;

import static io.restassured.RestAssured.given;
import static praktikum.config.Endpoints.INGREDIENTS;
import static praktikum.config.Endpoints.ORDERS;

public class OrderClient {

    @Step("Get ingredients")
    public Response getIngredients() {
        return given()
                .spec(ApiSpecifications.requestSpecification())
                .when()
                .get(INGREDIENTS);
    }

    @Step("Create authorized order")
    public Response createOrder(
            String accessToken,
            OrderRequest orderRequest
    ) {
        return given()
                .spec(ApiSpecifications.requestSpecification())
                .header("Authorization", accessToken)
                .body(orderRequest.toMap())
                .when()
                .post(ORDERS);
    }

    @Step("Create order without authorization")
    public Response createOrderWithoutAuthorization(
            OrderRequest orderRequest
    ) {
        return given()
                .spec(ApiSpecifications.requestSpecification())
                .body(orderRequest.toMap())
                .when()
                .post(ORDERS);
    }

    @Step("Get authorized user orders")
    public Response getUserOrders(String accessToken) {
        return given()
                .spec(ApiSpecifications.requestSpecification())
                .header("Authorization", accessToken)
                .when()
                .get(ORDERS);
    }

    @Step("Get orders without authorization")
    public Response getUserOrdersWithoutAuthorization() {
        return given()
                .spec(ApiSpecifications.requestSpecification())
                .when()
                .get(ORDERS);
    }
}