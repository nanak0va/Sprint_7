package ru.yandex;

import static io.qameta.allure.SeverityLevel.*;
import static org.apache.http.HttpStatus.*;
import static org.hamcrest.CoreMatchers.equalTo;

import io.qameta.allure.*;
import io.qameta.allure.junit4.DisplayName;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import ru.yandex.dto.Courier;

@Epic("API Тесты")
@Feature("Регистрация нового курьера API /api/v1/courier")
public class СreateСourierTest extends BaseTest {

    public static final String NOT_ENOUGHT_DATA = "Недостаточно данных для создания учетной записи";
    public static final String THIS_LOGIN_IS_ALREADY_IN_USE = "Этот логин уже используется";

    @Override
    @Before
    public void init() {}

    @Override
    @After
    @Step("Очищаем тестовые данные на стенде")
    public void tearDown() {
        if (courier != null) {
            courierId = service.loginCourierAndGetId(courier);
            if (courierId != null) {
                service.deleteCourier(courierId);
            }
        }
    }

    @Test
    @Story("Создание нового курьера")
    @DisplayName("Создание курьера с валидными данными")
    @Description("Проверка, что можно создать курьера с корректными данными и возвращается ok: true")
    @Severity(CRITICAL)
    public void shouldCreateCourierWithValidData() {
        courier = new Courier(service.getUniqueLogin(), COURIER_PASSWORD, COURIER_FIRST_NAME);

        service.createCourier(courier).statusCode(SC_CREATED).body("ok", equalTo(true));
    }

    @Test
    @Story("Создание нового курьера")
    @DisplayName("Нельзя создать двух курьеров с одинаковым логином")
    @Description("Повторная попытка регистрации курьера с существующим логином должна вернуть 409")
    @Severity(CRITICAL)
    public void shouldNotCreateCourierWithDuplicateLogin() {
        courier = new Courier(service.getUniqueLogin(), COURIER_PASSWORD, COURIER_FIRST_NAME);

        service.createCourier(courier).statusCode(SC_CREATED).body("ok", equalTo(true));

        service.createCourier(courier).statusCode(SC_CONFLICT).body("message", equalTo(THIS_LOGIN_IS_ALREADY_IN_USE));
    }

    @Test
    @Story("Валидация обязательных полей")
    @DisplayName("Ошибка при создании курьера без логина")
    @Description("Если не передан логин — сервер должен вернуть ошибку 400")
    @Severity(NORMAL)
    public void shouldNotCreateCourierWithoutLogin() {
        courier = new Courier(null, COURIER_PASSWORD, COURIER_FIRST_NAME);

        service.createCourier(courier).statusCode(SC_BAD_REQUEST).body("message", equalTo(NOT_ENOUGHT_DATA));
    }

    @Test
    @Story("Валидация обязательных полей")
    @DisplayName("Ошибка при создании курьера без пароля")
    @Description("Если не передан пароль — сервер должен вернуть ошибку 400")
    @Severity(NORMAL)
    public void shouldNotCreateCourierWithoutPassword() {
        courier = new Courier(service.getUniqueLogin(), null, COURIER_FIRST_NAME);

        service.createCourier(courier).statusCode(SC_BAD_REQUEST).body("message", equalTo(NOT_ENOUGHT_DATA));
    }

    @Test
    @Story("Валидация обязательных полей")
    @DisplayName("Ошибка при создании курьера без логина и пароля")
    @Description("Если не переданы логин и пароль — сервер должен вернуть ошибку 400")
    @Severity(NORMAL)
    public void shouldNotCreateCourierWithoutLoginAndPassword() {
        courier = new Courier(null, null, COURIER_FIRST_NAME);

        service.createCourier(courier).statusCode(SC_BAD_REQUEST).body("message", equalTo(NOT_ENOUGHT_DATA));
    }

    @Test
    @Story("Валидация обязательных полей")
    @DisplayName("Можно создать курьера без имени")
    @Description("Поле firstName — опциональное, курьера можно создать без него")
    @Severity(TRIVIAL)
    public void shouldCreateCourierWithoutFirstName() {
        courier = new Courier(service.getUniqueLogin(), COURIER_PASSWORD, null);

        service.createCourier(courier).statusCode(SC_CREATED).body("ok", equalTo(true));
    }
}
