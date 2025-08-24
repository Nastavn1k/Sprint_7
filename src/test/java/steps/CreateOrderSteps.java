package steps;

import io.qameta.allure.Step;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import model.OrderModel;

import java.util.List;

import static data.TestData.*;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;

public class CreateOrderSteps {

    public static final String PATH_CANCEL_ORDER = "/api/v1/orders/cancel";
    public static final String PATH_CREATE_ORDER = "/api/v1/orders";

    @Step("Создать заказ с определенным цветом")
    public static Response createOrderWithColour(List<String> colour) {
        OrderModel order = new OrderModel()
                .setFirstName(FIRST_NAME)
                .setLastName(LAST_NAME)
                .setAddress(ADDRESS)
                .setMetroStation(METRO_STATION)
                .setPhone(PHONE)
                .setRentTime(RENT_TIME)
                .setDeliveryDate(DELIVERY_DATE)
                .setComment(COMMENT)
                .setColor(colour);

                return given()
                .log().all()
                .contentType(ContentType.JSON)
                .body(order)
                .when()
                .post(PATH_CREATE_ORDER)
                .then()
                .extract().response();
    }

    @Step("Проверка создания заказа: статус 201 и наличие track")
    public static void checkOrderCreated(Response orderResponse) {
        orderResponse.then()
                .statusCode(201)
                .body("track", notNullValue());

    }

    @Step("Отмена заказа по номеру track")
    public static void cancelOrder(Response response) {
        int track = response.jsonPath().getInt("track");
        given()
                .log().all()
                .contentType(ContentType.JSON)
                .queryParam("track", track)
                .when()
                .put(PATH_CANCEL_ORDER)
                .then()
                .statusCode(200)
                .body("ok", equalTo(true));
    }

    @Step("Создать заказ без предпочитаемого цвета")
    public static Response createOrderWithoutColour() {
        OrderModel order = new OrderModel()
                .setFirstName(FIRST_NAME)
                .setLastName(LAST_NAME)
                .setAddress(ADDRESS)
                .setMetroStation(METRO_STATION)
                .setPhone(PHONE)
                .setRentTime(RENT_TIME)
                .setDeliveryDate(DELIVERY_DATE)
                .setComment(COMMENT);

        return given()
                .log().all()
                .contentType(ContentType.JSON)
                .body(order)
                .when()
                .post(PATH_CREATE_ORDER)
                .then()
                .extract().response();
    }
}