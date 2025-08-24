package tests;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;

import java.util.List;

import static data.TestData.*;
import static steps.CreateOrderSteps.*;

@RunWith(Parameterized.class)
public class CreateOrderTest {

    Response orderResponse;
    private List<String> colour;

    public CreateOrderTest(List<String> colour) {
        this.colour = colour;
    }

    @Parameterized.Parameters
    public static Object[][] getData() {
        return new Object[][] {
                {COLOR_BLACK},
                {COLOR_GREY},
                {COLOR_BLACK_AND_GREY},
                {COLOR_NONE}
        };
    }

    @Before
    public void setUp() {
        RestAssured.baseURI = BASE_URL;
    }

    @Test
    public void createOrders() {
        orderResponse =
                createOrderWithColour(colour);
        checkOrderCreated(orderResponse);
    }

    @After
    public void cleanUp() {
        cancelOrder(orderResponse);
    }
}