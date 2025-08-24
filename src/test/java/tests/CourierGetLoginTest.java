package tests;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import model.CourierBuilder;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import static data.TestData.*;
import static steps.CourierGetLoginSteps.*;
import static steps.CreateCourierSteps.*;

public class CourierGetLoginTest {

    CourierBuilder courier;
    CourierBuilder fakeCourier;
    Response courierAccount;
    Response getLoginResponse;

    @Before
    public void setUp() {
        RestAssured.baseURI = BASE_URL;
        courier = new CourierBuilder.Builder()
                .withLogin(RANDOM_LOGIN)
                .withPassword(RANDOM_PASSWORD)
                .build();
        courierAccount =
                createCourier(courier);
    }

    @Test
    public void correctCourierGetLogin() {
        fakeCourier = new CourierBuilder.Builder()
                .withLogin(RANDOM_LOGIN)
                .withPassword(RANDOM_PASSWORD)
                .build();
        getLoginResponse =
                getLogin(fakeCourier);
        checkCorrectGetLogin(getLoginResponse);

    }

    @Test
    public void courierGetLoginWithoutLogin() {
        fakeCourier = new CourierBuilder.Builder()
                .withPassword(RANDOM_PASSWORD)
                .build();
        getLoginResponse =
                getLogin(fakeCourier);
        checkGetLoginWithoutLogin(getLoginResponse);
    }

    @Test
//  Сервер не отвечает в случае попытки получения логина без пароля
    public void courierGetLoginWithoutPassword() {
        fakeCourier = new CourierBuilder.Builder()
                .withLogin(RANDOM_LOGIN)
                .build();
        getLoginResponse =
                getLogin(fakeCourier);
        checkGetLoginWithoutPassword(getLoginResponse);
    }

    @Test
//  Сервер не отвечает в случае попытки получения логина без тела запроса
    public void courierGetLoginWithoutBody() {
        fakeCourier = new CourierBuilder.Builder()
                .build();
        getLoginResponse =
                getLogin(fakeCourier);
        checkGetLoginWithoutBody(getLoginResponse);

    }

    @Test
    public void courierGetLoginWithWrongLogin() {
        fakeCourier = new CourierBuilder.Builder()
                .withLogin(getRandomLogin())
                .withPassword(RANDOM_PASSWORD)
                .build();
        getLoginResponse =
                getLogin(fakeCourier);
        checkGetLoginWithWrongLogin(getLoginResponse);
    }

    @Test
    public void courierGetLoginWithWrongPassword() {
        fakeCourier = new CourierBuilder.Builder()
                .withLogin(RANDOM_LOGIN)
                .withPassword(getRandomPassword())
                .build();
        getLoginResponse =
                getLogin(fakeCourier);
        checkGetLoginWithWrongPassword(getLoginResponse);
    }

    @Test
    public void courierGetLoginWithWrongData() {
        fakeCourier = new CourierBuilder.Builder()
                .withLogin(getRandomLogin())
                .withPassword(getRandomPassword())
                .build();
        getLoginResponse =
                getLogin(fakeCourier);
        checkGetLoginWithNonexistentData(getLoginResponse);
    }

    @After
    public void cleanUp() {
        if (courierAccount.then().extract().statusCode() == 201){
            int actualID = getLogin(courier).jsonPath().getInt("id");
            Response responseDelete =
                    deleteCourier(actualID);
            checkStatusAfterDelete(responseDelete);
        }
    }
}
