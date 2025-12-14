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
import static org.hamcrest.Matchers.notNullValue;

@DisplayName("Логин курьера")
public class CourierLoginTest extends ApiTestBase {

    private CourierClient courierClient;
    private Courier courier;
    private Integer courierId;

    @Before
    public void setUp() {
        courierClient = new CourierClient();
        String login = "login_" + System.currentTimeMillis();
        courier = new Courier(login, "password123", "Test");
        courierClient.createCourier(courier);

        ValidatableResponse loginResponse =
                courierClient.loginCourier(new CourierCredentials(courier.getLogin(), courier.getPassword()));
        courierId = loginResponse.extract().path("id");
    }

    @After
    public void tearDown() {
        if (courierId != null) {
            courierClient.deleteCourier(courierId);
        }
    }

    @Test
    @DisplayName("Курьер может авторизоваться")
    public void courierCanLogin() {
        courierClient.loginCourier(new CourierCredentials(courier.getLogin(), courier.getPassword()))
                .statusCode(SC_OK)
                .body("id", notNullValue());
    }

    @Test
    @DisplayName("Ошибка при неверном пароле")
    public void errorIfWrongPassword() {
        courierClient.loginCourier(new CourierCredentials(courier.getLogin(), "wrong"))
                .statusCode(SC_NOT_FOUND);
    }

    @Test
    @DisplayName("Ошибка, если не передать логин")
    public void errorIfNoLogin() {
        courierClient.loginCourier(new CourierCredentials(null, courier.getPassword()))
                .statusCode(SC_BAD_REQUEST);
    }

    @Test
    @DisplayName("Ошибка, если не передать пароль")
    public void errorIfNoPassword() {
        courierClient.loginCourier(new CourierCredentials(courier.getLogin(), null))
                .statusCode(SC_BAD_REQUEST);
    }
}
