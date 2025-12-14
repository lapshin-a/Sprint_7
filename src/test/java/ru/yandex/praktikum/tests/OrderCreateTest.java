package ru.yandex.praktikum.tests;

import io.qameta.allure.junit4.DisplayName;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import ru.yandex.praktikum.base.ApiTestBase;
import ru.yandex.praktikum.client.OrderClient;
import ru.yandex.praktikum.model.Order;

import java.util.List;

import static org.apache.http.HttpStatus.SC_CREATED;
import static org.hamcrest.Matchers.notNullValue;

@RunWith(Parameterized.class)
@DisplayName("Создание заказа")
public class OrderCreateTest extends ApiTestBase {

    private final List<String> colors;

    public OrderCreateTest(List<String> colors) {
        this.colors = colors;
    }

    @Parameterized.Parameters(name = "Цвета: {0}")
    public static Object[][] orderColors() {
        return new Object[][]{
                {List.of("BLACK")},
                {List.of("GREY")},
                {List.of("BLACK", "GREY")},
                {null}
        };
    }

    @Test
    @DisplayName("Создание заказа с разными цветами")
    public void canCreateOrderWithDifferentColors() {
        OrderClient orderClient = new OrderClient();

        Order order = new Order();
        order.setFirstName("Тест");
        order.setLastName("Тестов");
        order.setAddress("Москва, Тестовая улица, 1");
        order.setMetroStation("1");
        order.setPhone("+79991234567");
        order.setRentTime(2);
        order.setDeliveryDate("2025-12-20");
        order.setComment("Тестовый заказ");
        order.setColor(colors);

        orderClient.createOrder(order)
                .statusCode(SC_CREATED)
                .body("track", notNullValue());
    }
}
