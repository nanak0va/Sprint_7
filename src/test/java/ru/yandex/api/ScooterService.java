package ru.yandex.api;

import static org.apache.http.HttpStatus.SC_OK;
import static ru.yandex.api.Endpoints.*;

import io.qameta.allure.Step;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import java.util.Map;
import ru.yandex.dto.AuthForm;
import ru.yandex.dto.Courier;
import ru.yandex.dto.Order;

public class ScooterService extends AbstractService {

    private static final String BASE_URI = "https://qa-scooter.praktikum-services.ru";
    private static final String CONTENT_TYPE = "application/json";

    public ScooterService() {
        super(BASE_URI, CONTENT_TYPE);
    }

    @Step("Отправляем запрос на создание курьера")
    public ValidatableResponse createCourier(Courier courier) {
        return post(COURIER_CREATE.getPath(), courier).then();
    }

    @Step("Отправляем запрос на вход курьера")
    public ValidatableResponse loginCourier(Courier courier) {
        return post(COURIER_LOGIN.getPath(), new AuthForm(courier.getLogin(), courier.getPassword()))
                .then();
    }

    @Step("Отправляем запрос на вход курьера и получаем ID")
    public String loginCourierAndGetId(Courier courier) {
        ValidatableResponse response = loginCourier(courier);
        if (response.extract().statusCode() == SC_OK) {
            return response.extract().body().path("id").toString();
        }
        return null;
    }

    @Step("Отправляем запрос на удаление курьера")
    public ValidatableResponse deleteCourier(String courierId) {
        return delete(COURIER_DELETE.getPathWithId(courierId), Map.of("id", courierId))
                .then();
    }

    @Step("Отправляем запрос на пинг")
    public ValidatableResponse ping() {
        return get(PING.getPath()).then();
    }

    @Step("Отправляем запрос на создание заказа")
    public ValidatableResponse createOrder(Order order) {
        return post(ORDERS.getPath(), order).then();
    }

    @Step("Отправляем запрос на получение списка заказов")
    public ValidatableResponse getOrders(Map<String, String> params) {
        return get(ORDERS.getPath(), params).then();
    }

    public String getUniqueLogin() {
        return "courier" + System.currentTimeMillis();
    }
}
