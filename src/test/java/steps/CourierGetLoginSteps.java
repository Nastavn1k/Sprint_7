package steps;

import io.qameta.allure.Step;
import io.restassured.RestAssured;
import io.restassured.config.HttpClientConfig;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import model.CourierBuilder;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;

public class CourierGetLoginSteps {
    public static final String PATH_GET_LOGIN = "/api/v1/courier/login";

    @Step("Получение логина курьера")
    public static Response getLogin(CourierBuilder courierBuilder) {
        return given()
                .log().all()
                .contentType(ContentType.JSON)
                .body(courierBuilder)
                .config(RestAssured.config()
                        .httpClient(HttpClientConfig.httpClientConfig()
                                .setParam("http.connection.timeout", 10000)
                                .setParam("http.socket.timeout", 10000)))
                .when()
                .post(PATH_GET_LOGIN)
                .then()
                .extract().response();
    }

    @Step("Проверка ответа после корректного получения логина")
    public static void checkCorrectGetLogin(Response getLoginResponse) {
        getLoginResponse.then()
                .statusCode(200)
                .body("id", notNullValue());
    }

    @Step("Проверка ответа после попытки получения лонгина без ввода логина")
    public static void checkGetLoginWithoutLogin(Response getLoginResponse) {
        getLoginResponse.then()
                .statusCode(400)
                .body("message", equalTo("Недостаточно данных для входа"));
    }

    @Step("Проверка ответа после получения логина без ввода пароля")
    public static void checkGetLoginWithoutPassword(Response getLoginResponse) {
        getLoginResponse.then()
                .statusCode(400)
                .body("message", equalTo("Недостаточно данных для входа"));
    }

    @Step("Проверка ответа после попытки получения логина без ввода данных")
    public static void checkGetLoginWithoutBody(Response getLoginResponse) {
        getLoginResponse.then()
                .statusCode(400)
                .body("message", equalTo("Недостаточно данных для входа"));
    }

    @Step("Проверка ответа после получения логина при вводе неверного логина")
    public static void checkGetLoginWithWrongLogin(Response getLoginResponse) {
        getLoginResponse.then()
                .statusCode(404)
                .body("message", equalTo("Учетная запись не найдена"));
    }

    @Step("Проверка ответа после получения логина с неверным паролем")
    public static void checkGetLoginWithWrongPassword(Response getLoginResponse) {
        getLoginResponse.then().statusCode(404)
                .body("message", equalTo("Учетная запись не найдена"));
    }

    @Step("Проверка ответа после получения логина с несуществующими данными")
    public static void checkGetLoginWithNonexistentData(Response getLoginResponse) {
        getLoginResponse.then()
                .statusCode(404)
                .body("message", equalTo("Учетная запись не найдена"));
    }
}
