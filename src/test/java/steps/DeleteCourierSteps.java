package steps;

import io.qameta.allure.Step;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class DeleteCourierSteps {
    public static final String PATH_DELETE_COURIER = "/api/v1/courier";

    @Step("Удаление курьера")
    public static Response deleteCourier(int idCourier) {
        return given()
                .when()
                .delete(PATH_DELETE_COURIER+"/"+idCourier)
                .then()
                .extract().response();
    }

    @Step("Проверка ответа после корректного удаления курьера")
    public static void checkAfterCorrectDelete(Response deleteResponse) {
        deleteResponse.then()
                .statusCode(200)
                .body("ok", equalTo(true));
    }

    @Step("Удаление курьера без ID")
    public static Response deleteCourierWithoutID() {
        return given()
                .when()
                .delete(PATH_DELETE_COURIER)
                .then()
                .extract().response();
    }

    @Step("Проверка ответа после удаления курьера без ID")
    public static void checkAfterDeleteWithoutID(Response deleteResponse) {
        deleteResponse.then()
                .statusCode(404)
                .body("message", equalTo("Not Found."));
    }

    @Step("Удаление курьера с несуществующим ID")
    public static Response deleteWithNonexistentID(int idCourier) {
        return given()
                .when()
                .delete(PATH_DELETE_COURIER + "/" + (idCourier + 1))
                .then()
                .extract().response();
    }

    @Step("Проверка ответа после удаления курьера с использованием несуществующего ID")
    public static void checkAfterDeleteWithNonexistentID(Response deleteResponse) {
        deleteResponse.then()
                .statusCode(404)
                .body("message", equalTo("Курьера с таким id нет."));
    }
}
