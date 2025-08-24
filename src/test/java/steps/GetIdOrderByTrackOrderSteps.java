package steps;

import io.qameta.allure.Step;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;

public class GetIdOrderByTrackOrderSteps {

    public static final String PATH_ORDER_BY_TRACK = "/api/v1/orders/track";

    @Step("Корректное получение ID заказа по track номеру")
    public static Response getIdOrderByTrackOrder(int track) {
        return given()
                .log().all()
                .contentType(ContentType.JSON)
                .queryParam("t", track)
                .when()
                .get(PATH_ORDER_BY_TRACK)
                .then()
                .extract().response();
    }

    @Step("Проверка ответа после корректного получения ID заказа по track номеру")
    public static void checkCorrectGetIdOrderByTrackOrder(Response response) {
        response.then()
                .statusCode(200)
                .body("order", notNullValue());
    }

    @Step("Получение ID заказа без track номера")
    public static Response getIdOrderWithoutTrackOrder() {
        return given()
                .log().all()
                .contentType(ContentType.JSON)
                .when()
                .get(PATH_ORDER_BY_TRACK)
                .then()
                .extract().response();
    }

    @Step("Проверка ответа после попытки получения ID заказа без track номера")
    public static void checkGetIdOrderWithoutTrackOrder(Response response) {
        response.then()
                .statusCode(400)
                .body("message", equalTo("Недостаточно данных для поиска"));
    }

    @Step("Получение ID заказа с несуществующим track номером")
    public static Response getIdOrderWithNonexistentTrack(int track) {
        return given()
                .log().all()
                .contentType(ContentType.JSON)
                .queryParam("t", track + 1)
                .when()
                .get(PATH_ORDER_BY_TRACK)
                .then()
                .extract().response();
    }

    @Step("Проверка ответа после попытки получения ID заказа с несуществующим track номером")
    public static void checkGetIdOrderWithNonexistentTrack(Response response) {
        response.then()
                .statusCode(404)
                .body("message", equalTo("Заказ не найден"));
    }
}
