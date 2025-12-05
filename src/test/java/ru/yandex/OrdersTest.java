package ru.yandex;

import static org.apache.http.HttpStatus.SC_OK;
import static org.hamcrest.Matchers.lessThanOrEqualTo;
import static org.hamcrest.Matchers.notNullValue;

import io.qameta.allure.*;
import io.qameta.allure.junit4.DisplayName;
import java.util.Map;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

@Epic("API Тесты")
@Feature("Получение списка заказов API /api/v1/orders")
public class OrdersTest extends BaseTest {

    @Test
    @Story("Фильтрация и пагинация заказов")
    @DisplayName("Получение списка заказов с лимитом 3")
    @Description("Проверяем, что при указании limit=3 возвращается не более 3 заказов")
    @Step("Получение списка заказов с лимитом 3")
    public void shouldGetOrdersWithLimitThree() {

        service.getOrders(Map.of("limit", "3"))
                .statusCode(SC_OK)
                .body("orders", notNullValue())
                .body("orders.size()", lessThanOrEqualTo(3));
    }

    @Override
    @Before
    public void init() {}

    @Override
    @After
    public void tearDown() {}
}
