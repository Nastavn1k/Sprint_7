package steps;

import io.qameta.allure.Step;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class AcceptOrderSteps {
    public static final String PATH_ACCEPT_ORDER = "/api/v1/orders/accept/{id}";
    public static final String PATH_ACCEPT_ORDER_NO_ORDER_ID = "/api/v1/orders/accept/";
    public static final String PATH_CANCEL_ORDER = "/api/v1/orders/cancel";
    public static final String PATH_FINISH_ORDER = "/api/v1/orders/finish/";

    @Step("Корректное принятие заказа")
    public static Response acceptOrder(int orderID, int idCourier) {
        return given()
                .log().all()
                .contentType(ContentType.JSON)
                .pathParam("id", orderID)
                .queryParam("courierId", idCourier)
                .when()
                .put(PATH_ACCEPT_ORDER)
                .then()
                .extract().response();
    }

    @Step("Проверка ответа после корректного создания заказа")
    public static void checkCorrectAcceptOrder(Response acceptOrderResponse) {
        acceptOrderResponse.then()
                .statusCode(200)
                .body("ok", equalTo(true));
    }

    @Step("Завершение заказа")
    public static void finishOrder(int orderID) {
        given()
                .log().all()
                .contentType(ContentType.JSON)
                .when()
                .put(PATH_FINISH_ORDER + orderID)
                .then()
                .statusCode(200)
                .body("ok", equalTo(true));
    }

    @Step("Принятие заказа без передачи id курьера")
    public static Response acceptOrderWithoutIDCourier(int orderID) {
        return given()
                .log().all()
                .contentType(ContentType.JSON)
                .pathParam("id", orderID)
                .when()
                .put(PATH_ACCEPT_ORDER)
                .then()
                .extract().response();
    }

    @Step("Проверка ответа после создания заказа без передачи id курьера")
    public static void checkAcceptOrderWithoutIDCourier(Response acceptOrderResponse) {
        acceptOrderResponse.then()
                .statusCode(400)
                .body("message", equalTo("Недостаточно данных для поиска"));
    }

    @Step("Отмена заказа по номеру track")
    public static void cancelOrderByTrack(int track) {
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

    @Step("Принятие заказа при передаче неверного id курьера")
    public static Response acceptOrderWithNonexistentIDCourier(int orderID, int idCourier) {
        return given()
                .log().all()
                .contentType(ContentType.JSON)
                .pathParam("id", orderID)
                .queryParam("courierId", idCourier + 1)
                .when()
                .put(PATH_ACCEPT_ORDER)
                .then()
                .extract().response();
    }

    @Step("Проверка ответа после создания заказа при передаче неверного id курьера")
    public static void checkAcceptOrderWithNonexistentIDCourier(Response acceptOrderResponse) {
        acceptOrderResponse.then()
                .statusCode(404)
                .body("message", equalTo("Курьера с таким id не существует"));
    }

    @Step("Принятие заказа без передачи id заказа")
    public static Response acceptOrderWithoutOrderID(int idCourier) {
        return given()
                .log().all()
                .contentType(ContentType.JSON)
                .when()
                .put(PATH_ACCEPT_ORDER_NO_ORDER_ID + idCourier)
                .then()
                .extract().response();
    }

    @Step("Проверка ответа после создания заказа без передачи id заказа")
    public static void checkAcceptOrderWithoutOrderID(Response acceptOrderResponse) {
        acceptOrderResponse.then()
                .statusCode(400)
                .body("message", equalTo("Недостаточно данных для поиска"));
    }

    @Step("Принятие заказа при передаче неверного id заказа")
    public static Response acceptOrderWithNonexistentOrderID(int orderID, int idCourier) {
        return given()
                .log().all()
                .contentType(ContentType.JSON)
                .pathParam("id", orderID + 1)
                .queryParam("courierId", idCourier)
                .when()
                .put(PATH_ACCEPT_ORDER)
                .then()
                .extract().response();
    }

    @Step("Проверка ответа после создания заказа при передаче неверного id заказа")
    public static void checkAcceptOrderWithNonexistentOrderID(Response acceptOrderResponse) {
        acceptOrderResponse.then()
                .statusCode(404)
                .body("message", equalTo("Заказа с таким id не существует"));
    }
}
