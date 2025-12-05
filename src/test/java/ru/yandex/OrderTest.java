package ru.yandex;

import static io.qameta.allure.SeverityLevel.CRITICAL;
import static org.apache.http.HttpStatus.SC_CREATED;
import static org.hamcrest.CoreMatchers.notNullValue;

import io.qameta.allure.*;
import io.qameta.allure.junit4.DisplayName;
import java.util.Arrays;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import ru.yandex.dto.Order;

@Epic("API Тесты")
@Feature("Создание заказа API /api/v1/orders")
@RunWith(Parameterized.class)
public class OrderTest extends BaseTest {

    private final String firstName;
    private final String lastName;
    private final String address;
    private final String metroStation;
    private final String phone;
    private final int rentTime;
    private final String deliveryDate;
    private final String comment;
    private final String[] color;

    public OrderTest(
            String firstName,
            String lastName,
            String address,
            String metroStation,
            String phone,
            int rentTime,
            String deliveryDate,
            String comment,
            String[] color) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.address = address;
        this.metroStation = metroStation;
        this.phone = phone;
        this.rentTime = rentTime;
        this.deliveryDate = deliveryDate;
        this.comment = comment;
        this.color = color;
    }

    @Parameterized.Parameters
    public static Object[][] getData() {
        return new Object[][] {
            {
                "Анна",
                "Иванова",
                "Москва, ул. Ленина, д. 15, кв. 42",
                "1",
                "+7 915 123 45 67",
                3,
                "2024-01-20",
                "Оставить у двери",
                new String[] {"BLACK"}
            },
            {
                "Дмитрий",
                "Сидоров",
                "Москва, проспект Мира, д. 100",
                "5",
                "+7 925 234 56 78",
                1,
                "2024-01-21",
                "",
                new String[] {"GREY"}
            },
            {
                "Елена",
                "Петрова",
                "Москва, Новый Арбат, д. 25",
                "10",
                "+7 935 345 67 89",
                7,
                "2024-01-25",
                "Не звонить",
                new String[] {"BLACK", "GREY"}
            },
            {
                "Мария",
                "Смирнова",
                "Москва, Кутузовский проспект, д. 57",
                "20",
                "+7 955 567 89 01",
                2,
                "2024-02-05",
                "Во дворе",
                new String[] {}
            }
        };
    }

    @Test
    @Story("Создание заказа")
    @DisplayName("Проверка создания заказа с различными данными")
    @Description(
            "Параметризованный тест проверяет успешное создание заказа с разными комбинациями данных, включая обязательные и опциональные поля")
    @Severity(CRITICAL)
    @Step("Создаем заказ")
    public void shouldCreateOrderWithDifferentData() {
        Order order = new Order(
                firstName,
                lastName,
                address,
                metroStation,
                phone,
                rentTime,
                deliveryDate,
                comment,
                Arrays.asList(color));

        service.createOrder(order).statusCode(SC_CREATED).body("track", notNullValue());
    }

    @Override
    @Before
    public void init() {}

    @Override
    @After
    public void tearDown() {}
}
