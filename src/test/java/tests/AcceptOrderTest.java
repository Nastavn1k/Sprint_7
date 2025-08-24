package tests;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import model.CourierBuilder;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import static data.TestData.*;
import static steps.AcceptOrderSteps.*;
import static steps.CourierGetLoginSteps.checkCorrectGetLogin;
import static steps.CourierGetLoginSteps.getLogin;
import static steps.CreateCourierSteps.checkCreateCourier;
import static steps.CreateCourierSteps.createCourier;
import static steps.CreateOrderSteps.*;
import static steps.DeleteCourierSteps.checkAfterCorrectDelete;
import static steps.DeleteCourierSteps.deleteCourier;
import static steps.GetIdOrderByTrackOrderSteps.checkCorrectGetIdOrderByTrackOrder;
import static steps.GetIdOrderByTrackOrderSteps.getIdOrderByTrackOrder;

public class AcceptOrderTest {
    Response orderResponse;
    Response responseCreateCourier;
    Response getLoginResponse;
    Response deleteResponse;
    Response acceptOrderResponse;
    Response responseGetIdOrderByTrackOrder;
    int track;
    int idCourier;
    int orderID;
    CourierBuilder courier;

    @Before
    public void setUp() {
        RestAssured.baseURI = BASE_URL;
        orderResponse =
                createOrderWithoutColour();
        checkOrderCreated(orderResponse);
        track = orderResponse.jsonPath().getInt("track");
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
        responseGetIdOrderByTrackOrder =
                getIdOrderByTrackOrder(track);
        checkCorrectGetIdOrderByTrackOrder(responseGetIdOrderByTrackOrder);
        orderID = responseGetIdOrderByTrackOrder.jsonPath().getInt("order.id");
    }

    @Test
    public void correctAcceptOrder() {
        acceptOrderResponse =
                acceptOrder(orderID, idCourier);
        checkCorrectAcceptOrder(acceptOrderResponse);
        finishOrder(orderID);
    }

    @Test
    public void processAcceptOrderWithoutIDCourier() {
        acceptOrderResponse =
                acceptOrderWithoutIDCourier(orderID);
        checkAcceptOrderWithoutIDCourier(acceptOrderResponse);
        cancelOrderByTrack(track);
    }

    @Test
    public void processAcceptOrderWithNonexistentIDCourier() {
        acceptOrderResponse =
                acceptOrderWithNonexistentIDCourier(orderID, idCourier);
        checkAcceptOrderWithNonexistentIDCourier(acceptOrderResponse);
        cancelOrderByTrack(track);
    }

    @Test
    public void processAcceptOrderWithoutOrderID() {
        acceptOrderResponse =
                acceptOrderWithoutOrderID(idCourier);
        checkAcceptOrderWithoutOrderID(acceptOrderResponse);
        cancelOrderByTrack(track);
    }

    @Test
    public void processAcceptOrderWithNonexistentOrderID() {
        acceptOrderResponse =
                acceptOrderWithNonexistentOrderID(orderID, idCourier);
        checkAcceptOrderWithNonexistentOrderID(acceptOrderResponse);
        cancelOrderByTrack(track);
    }

    @After
    public void cleanUp() {
        deleteResponse =
                deleteCourier(idCourier);
        checkAfterCorrectDelete(deleteResponse);
    }
}
