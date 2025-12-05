package ru.yandex;

import static io.qameta.allure.SeverityLevel.BLOCKER;
import static io.qameta.allure.SeverityLevel.CRITICAL;
import static org.apache.http.HttpStatus.*;
import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.CoreMatchers.notNullValue;

import io.qameta.allure.*;
import io.qameta.allure.junit4.DisplayName;
import org.junit.Test;
import ru.yandex.dto.Courier;

@Epic("API Тесты")
@Feature("Вход курьера API /api/v1/courier/login")
public class LoginCourierTest extends BaseTest {

    public static final String ACCOUNT_NOT_FOUND = "Учетная запись не найдена";

    @Test
    @Story("Успешный вход")
    @DisplayName("Проверка входа курьера с существующим логином")
    @Description("Вход курьера с существующим логином и паролем возвращает статус 200 и id курьера")
    @Severity(BLOCKER)
    public void loginCourierTest() {
        service.loginCourier(courier).statusCode(SC_OK).body("id", notNullValue());
    }

    @Test
    @Story("Успешный вход")
    @DisplayName("Проверка входа курьера с правильным логином и неправильным паролем")
    @Description(
            "Если передан существующий логин, но неверный пароль — сервер возвращает 404 и сообщение 'Учетная запись не найдена'")
    @Severity(CRITICAL)
    public void loginCourierWithCorrectLoginInvalidPasswordTest() {
        Courier testCourier = new Courier(courier.getLogin(), "invalid_password", null);
        service.loginCourier(testCourier).statusCode(SC_NOT_FOUND).body("message", equalTo(ACCOUNT_NOT_FOUND));
    }

    @Test
    @Story("Успешный вход")
    @DisplayName("Проверка входа курьера с неправильным логином и паролем")
    @Description(
            "Если переданы несуществующие логин и пароль — сервер возвращает 404 и сообщение 'Учетная запись не найдена'")
    @Severity(CRITICAL)
    public void loginCourierWithInvalidCredentialsTest() {
        Courier testCourier = new Courier("invalid_login", "invalid_password", null);
        service.loginCourier(testCourier).statusCode(SC_NOT_FOUND).body("message", equalTo(ACCOUNT_NOT_FOUND));
    }
}
