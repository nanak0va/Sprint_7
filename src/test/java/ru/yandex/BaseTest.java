package ru.yandex;

import static org.apache.http.HttpStatus.SC_CREATED;

import io.qameta.allure.Step;
import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.RestAssured;
import io.restassured.response.ValidatableResponse;
import org.junit.After;
import org.junit.Before;
import org.junit.BeforeClass;
import ru.yandex.api.ScooterService;
import ru.yandex.dto.Courier;

public class BaseTest {

    protected static ScooterService service;

    protected final String COURIER_PASSWORD = "supersecretpassword123";
    protected final String COURIER_FIRST_NAME = "Kitty";

    protected Courier courier;
    protected String courierId;

    @BeforeClass
    public static void setUp() {
        service = new ScooterService();
        RestAssured.filters(new AllureRestAssured());
    }

    @Before
    @Step("Создаем курьера для теста")
    public void init() {
        courier = new Courier(service.getUniqueLogin(), COURIER_PASSWORD, COURIER_FIRST_NAME);
        ValidatableResponse response = service.createCourier(courier);
        if (response.extract().statusCode() == SC_CREATED) {
            courierId = service.loginCourierAndGetId(courier);
        }
    }

    @After
    @Step("Очищаем тестовые данные на стенде")
    public void tearDown() {
        if (courierId != null) {
            service.deleteCourier(courierId);
        }
    }
}
