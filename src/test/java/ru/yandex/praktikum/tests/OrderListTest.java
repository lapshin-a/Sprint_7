package ru.yandex.praktikum.tests;

import io.qameta.allure.junit4.DisplayName;
import org.junit.Test;
import ru.yandex.praktikum.base.ApiTestBase;
import ru.yandex.praktikum.client.OrderClient;

import static org.apache.http.HttpStatus.SC_OK;
import static org.hamcrest.Matchers.greaterThan;
import static org.hamcrest.Matchers.hasSize;
import static org.hamcrest.Matchers.notNullValue;

@DisplayName("Список заказов")
public class OrderListTest extends ApiTestBase {

    @Test
    @DisplayName("В ответе возвращается список заказов")
    public void ordersListReturned() {
        OrderClient orderClient = new OrderClient();

        orderClient.getOrdersList()
                .statusCode(SC_OK)
                .body("orders", notNullValue())
                .body("orders", hasSize(greaterThan(0)));
    }
}
