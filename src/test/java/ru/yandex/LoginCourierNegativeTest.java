package ru.yandex;

import static org.apache.http.HttpStatus.SC_BAD_REQUEST;
import static org.hamcrest.CoreMatchers.equalTo;

import io.qameta.allure.*;
import io.qameta.allure.junit4.DisplayName;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import ru.yandex.dto.Courier;

@Epic("API Тесты")
@Feature("Вход курьера API /api/v1/courier/login")
@RunWith(Parameterized.class)
public class LoginCourierNegativeTest extends BaseTest {

    private static final String INSUFFICIENT_DATA_TO_LOGIN = "Недостаточно данных для входа";

    private final String login;
    private final String password;

    public LoginCourierNegativeTest(String login, String password) {
        this.login = login;
        this.password = password;
    }

    @Parameterized.Parameters
    public static Object[][] getData() {
        return new Object[][] {
            {null, "COURIER_PASSWORD"},
            {"", "COURIER_PASSWORD"},
            {"uniqueLogin123", null},
            {"uniqueLogin123", ""},
            {null, null},
            {"", ""}
        };
    }

    @Test
    @Story("Валидация обязательных полей")
    @DisplayName("Проверка входа курьера c пустыми логином или паролем")
    @Description(
            "Если в запросе на вход не передан логин или пароль (null или пустая строка) — сервер возвращает 400 и сообщение 'Недостаточно данных для входа'")
    public void loginCourierWithoutLoginOrPasswordTest() {
        Allure.step(String.format("Проверка входа курьера с парой логин-пароль: [%s, %s]", login, password), () -> {
            Courier testCourier = new Courier(login, password, null);

            service.loginCourier(testCourier)
                    .statusCode(SC_BAD_REQUEST)
                    .body("message", equalTo(INSUFFICIENT_DATA_TO_LOGIN));
        });
    }

    @Override
    @Before
    public void init() {}

    @Override
    @After
    public void tearDown() {}
}
