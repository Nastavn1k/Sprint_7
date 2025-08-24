package tests;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import model.CourierBuilder;
import org.junit.Before;
import org.junit.Test;

import static data.TestData.*;
import static steps.CourierGetLoginSteps.*;
import static steps.CreateCourierSteps.checkCreateCourier;
import static steps.CreateCourierSteps.createCourier;
import static steps.DeleteCourierSteps.*;

public class DeleteCourierTest {
    CourierBuilder courier;
    Response responseCreateCourier;
    Response getLoginResponse;
    Response deleteResponse;
    int idCourier;

    @Before
    public void setUp() {
        RestAssured.baseURI = BASE_URL;
        courier = new CourierBuilder.Builder()
                .withLogin(getRandomLogin())
                .withPassword(getRandomPassword())
                .build();
        responseCreateCourier =
                createCourier(courier);
        checkCreateCourier(responseCreateCourier);
        getLoginResponse =
                getLogin(courier);
        checkCorrectGetLogin(getLoginResponse);
        idCourier = getLoginResponse.jsonPath().getInt("id");
    }

    @Test
    public void correctDeleteCourier() {
        deleteResponse =
                deleteCourier(idCourier);
        checkAfterCorrectDelete(deleteResponse);
        getLoginResponse =
                getLogin(courier);
        checkGetLoginWithNonexistentData(getLoginResponse);
    }

    @Test
    public void deleteWithoutID() {
        deleteResponse =
                deleteCourierWithoutID();
        checkAfterDeleteWithoutID(deleteResponse);
        getLoginResponse =
                getLogin(courier);
        checkCorrectGetLogin(getLoginResponse);
        deleteResponse =
                deleteCourier(idCourier);
        checkAfterCorrectDelete(deleteResponse);
    }

    @Test
    public void deleteCourierWithNonexistentID() {
        deleteResponse =
                deleteWithNonexistentID(idCourier);
        checkAfterDeleteWithNonexistentID(deleteResponse);
        getLoginResponse =
                getLogin(courier);
        checkCorrectGetLogin(getLoginResponse);
        deleteResponse =
                deleteCourier(idCourier);
        checkAfterCorrectDelete(deleteResponse);
    }
}