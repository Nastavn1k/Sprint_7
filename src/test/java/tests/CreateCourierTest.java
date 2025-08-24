package tests;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import model.CourierBuilder;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import static data.TestData.*;
import static steps.CourierGetLoginSteps.getLogin;
import static steps.CreateCourierSteps.*;

public class CreateCourierTest {

    CourierBuilder courier;
    Response responseCreateCourier;

    @Before
    public void setUp() {
        RestAssured.baseURI = BASE_URL;
    }

    @Test
    public void correctCreateCourier() {
        courier = new CourierBuilder.Builder()
                .withLogin(getRandomLogin())
                .withPassword(getRandomPassword())
                .build();
        responseCreateCourier =
                createCourier(courier);
        checkCreateCourier(responseCreateCourier);
    }

    @Test
    public void sameCourierData() {
        courier = new CourierBuilder.Builder()
                .withLogin(getRandomLogin())
                .withPassword(getRandomPassword())
                .build();
        createCourier(courier);
        responseCreateCourier =
                createCourier(courier);
        checkSameCourierData(responseCreateCourier);
    }

    @Test
    public void createCourierWithoutLogin() {
        courier = new CourierBuilder.Builder()
                .withPassword(getRandomPassword())
                .build();
        responseCreateCourier =
                createCourier(courier);
        checkCourierWithoutLogin(responseCreateCourier);
    }

    @Test
    public void createCourierWithoutPassword() {
        courier = new CourierBuilder.Builder()
                .withLogin(getRandomLogin())
                .build();
        responseCreateCourier =
                createCourier(courier);
        checkCourierWithoutPassword(responseCreateCourier);
    }

    @Test
    public void createCourierWithoutBody() {
        courier = new CourierBuilder.Builder()
                .build();
        responseCreateCourier =
                createCourier(courier);
        checkCourierWithoutBody(responseCreateCourier);
    }

    @Test
    public void differentPasswordsForCourier() {
        courier = new CourierBuilder.Builder()
                .withLogin(RANDOM_LOGIN)
                .withPassword(getRandomPassword())
                .build();
        responseCreateCourier =
                createCourier(courier);
        CourierBuilder fakeCourier = new CourierBuilder.Builder()
                .withLogin(RANDOM_LOGIN)
                .withPassword(getRandomPassword())
                .build();
        Response responseCreateFakeCourier =
                createCourier(fakeCourier);
        checkDifferentPasswordsForCourier(responseCreateFakeCourier);
    }

    @After
    public void cleanUp() {
        if (responseCreateCourier.then().extract().statusCode() == 201){
            int actualID = getLogin(courier).jsonPath().getInt("id");
            Response responseDelete =
                    deleteCourier(actualID);
            checkStatusAfterDelete(responseDelete);

        }
    }
}
