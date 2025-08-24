package steps;

import io.qameta.allure.Step;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import model.CourierBuilder;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class CreateCourierSteps {
    public static final String PATH_CREATE_COURIER = "/api/v1/courier";
    public static final String PATH_DELETE_COURIER = "/api/v1/courier/";

    @Step("Корректное создание курьера")
    public static Response createCourier (CourierBuilder courierBuilder) {
        return given()
                .log().all()
                .contentType(ContentType.JSON)
                .body(courierBuilder)
                .when()
                .post(PATH_CREATE_COURIER)
                .then()
                .extract().response();
    }

    @Step("Проверка ответа после корректного создания курьера")
    public static void checkCreateCourier(Response responseCreateCourier) {
        responseCreateCourier.then()
                .statusCode(201)
                .body("ok", equalTo(true));
    }

    @Step("Проверка ответа после создания курьера с одинаковыми логином и паролем")
    public static void checkSameCourierData(Response responseCreateCourier) {
        responseCreateCourier.then()
                .statusCode(409)
                .body("message", equalTo("Этот логин уже используется. Попробуйте другой."));
    }

    @Step("Проверка ответа после создания курьера без логина")
    public static void checkCourierWithoutLogin (Response responseCreateCourier) {
        responseCreateCourier.then()
                .statusCode(400)
                .body("message", equalTo("Недостаточно данных для создания учетной записи"));
    }

    @Step("Проверка ответа после создания курьера без пароля")
    public static void checkCourierWithoutPassword(Response responseCreateCourier) {
        responseCreateCourier.then()
                .statusCode(400)
                .body("message", equalTo("Недостаточно данных для создания учетной записи"));

    }

    @Step("Проверка ответа после создания курьера без логина и пароля")
    public static void checkCourierWithoutBody(Response responseCreateCourier) {
        responseCreateCourier.then()
                .statusCode(400)
                .body("message", equalTo("Недостаточно данных для создания учетной записи"));
    }

    @Step("Проверка ответа после создания курьера с одинаковыми логинами и разными паролями")
    public static void checkDifferentPasswordsForCourier(Response responseCreateFakeCourier) {
        responseCreateFakeCourier.then()
                .statusCode(409)
                .body("message", equalTo("Этот логин уже используется. Попробуйте другой."));
    }

    @Step("Удаление курьера")
    public static Response deleteCourier(int actualID) {
            return given()
                    .when()
                    .delete(PATH_DELETE_COURIER+actualID)
                    .then()
                    .extract().response();
    }

    @Step("Проверка ответа после удаления курьера")
    public static void checkStatusAfterDelete(Response responseDelete) {
        responseDelete.then()
                .statusCode(200)
                .body("ok", equalTo(true));
    }
}