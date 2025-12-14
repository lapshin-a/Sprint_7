package ru.yandex.praktikum.tests;

import io.qameta.allure.junit4.DisplayName;
import io.restassured.response.ValidatableResponse;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import ru.yandex.praktikum.base.ApiTestBase;
import ru.yandex.praktikum.client.CourierClient;
import ru.yandex.praktikum.model.Courier;
import ru.yandex.praktikum.model.CourierCredentials;

import static org.apache.http.HttpStatus.*;
import static org.hamcrest.Matchers.equalTo;

@DisplayName("Создание курьера")
public class CourierCreateTest extends ApiTestBase {

    private CourierClient courierClient;
    private Courier courier;
    private Integer courierId;

    @Before
    public void setUp() {
        courierClient = new CourierClient();
        String login = "courier_" + System.currentTimeMillis();
        courier = new Courier(login, "password123", "Test");
    }

    @After
    public void tearDown() {
        if (courierId != null) {
            courierClient.deleteCourier(courierId);
        }
    }

    @Test
    @DisplayName("Курьера можно создать")
    public void courierCanBeCreated() {
        ValidatableResponse createResponse = courierClient.createCourier(courier);
        createResponse.statusCode(SC_CREATED)
                .body("ok", equalTo(true));

        ValidatableResponse loginResponse =
                courierClient.loginCourier(new CourierCredentials(courier.getLogin(), courier.getPassword()));
        courierId = loginResponse.extract().path("id");
    }

    @Test
    @DisplayName("Нельзя создать двух одинаковых курьеров")
    public void cannotCreateTwoSameCouriers() {
        courierClient.createCourier(courier);
        courierClient.createCourier(courier)
                .statusCode(SC_CONFLICT);
    }

    @Test
    @DisplayName("Ошибка, если нет логина")
    public void errorIfNoLogin() {
        courier.setLogin(null);
        courierClient.createCourier(courier)
                .statusCode(SC_BAD_REQUEST);
    }

    @Test
    @DisplayName("Ошибка, если нет пароля")
    public void errorIfNoPassword() {
        courier.setPassword(null);
        courierClient.createCourier(courier)
                .statusCode(SC_BAD_REQUEST);
    }
}
