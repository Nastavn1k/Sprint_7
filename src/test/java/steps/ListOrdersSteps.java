package steps;

import io.qameta.allure.Step;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.notNullValue;

public class ListOrdersSteps {
    public static final String PATH_GET_ORDER = "/api/v1/orders";

    @Step("Получить список заказов")
    public static Response takeListOfOrders() {
        return given()
                .log().all()
                .contentType(ContentType.JSON)
                .when()
                .get(PATH_GET_ORDER)
                .then()
                .extract().response();
    }

    @Step("Проверка статуса и тела при получении списка заказов")
    public static void checkListOrder(Response listOrderResponse) {
        listOrderResponse.then()
                .statusCode(200)
                .body("orders", notNullValue())
                .body("pageInfo", notNullValue())
                .body("availableStations", notNullValue());
    }
}
