package tests;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import static data.TestData.BASE_URL;
import static steps.AcceptOrderSteps.cancelOrderByTrack;
import static steps.CreateOrderSteps.checkOrderCreated;
import static steps.CreateOrderSteps.createOrderWithoutColour;
import static steps.GetIdOrderByTrackOrderSteps.*;

public class GetIdOrderByTrackOrderTest {
    Response orderResponse;
    Response responseGetIdOrder;
    int track;

    @Before
    public void setUp() {
        RestAssured.baseURI = BASE_URL;
        orderResponse =
                createOrderWithoutColour();
        checkOrderCreated(orderResponse);
        track = orderResponse.jsonPath().getInt("track");
    }

    @Test
    public void correctGetIdOrder() {
        responseGetIdOrder =
                getIdOrderByTrackOrder(track);
        checkCorrectGetIdOrderByTrackOrder(responseGetIdOrder);
    }

    @Test
    public void ProcessGetIdOrderWithoutTrackOrder() {
        responseGetIdOrder =
                getIdOrderWithoutTrackOrder();
        checkGetIdOrderWithoutTrackOrder(responseGetIdOrder);
    }

    @Test
    public void ProcessGetIdOrderWithNonexistentTrack() {
        responseGetIdOrder =
                getIdOrderWithNonexistentTrack(track);
        checkGetIdOrderWithNonexistentTrack(responseGetIdOrder);
    }

    @After
    public void cleanUp() {
        cancelOrderByTrack(track);
    }
}
