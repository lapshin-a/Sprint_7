package ru.yandex.praktikum.client;

import io.qameta.allure.Step;
import io.restassured.response.ValidatableResponse;
import ru.yandex.praktikum.model.Order;

import static io.restassured.RestAssured.given;

public class OrderClient {

    private static final String ORDER_PATH = "/api/v1/orders";

    @Step("Создать заказ")
    public ValidatableResponse createOrder(Order order) {
        return given()
                .header("Content-Type", "application/json")
                .body(order)
                .when()
                .post(ORDER_PATH)
                .then();
    }

    @Step("Получить список заказов")
    public ValidatableResponse getOrdersList() {
        return given()
                .when()
                .get(ORDER_PATH)
                .then();
    }
}
