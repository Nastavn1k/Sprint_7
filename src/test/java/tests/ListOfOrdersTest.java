package tests;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.junit.Before;
import org.junit.Test;

import static data.TestData.BASE_URL;
import static steps.ListOrdersSteps.checkListOrder;
import static steps.ListOrdersSteps.takeListOfOrders;

public class ListOfOrdersTest {
    Response listOrderResponse;

    @Before
    public void setUp() {
        RestAssured.baseURI = BASE_URL;
    }

    @Test
    public void takeOrders() {
        listOrderResponse =
                takeListOfOrders();
        checkListOrder(listOrderResponse);
    }
}
