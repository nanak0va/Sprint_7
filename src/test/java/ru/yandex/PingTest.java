package ru.yandex;

import static io.qameta.allure.SeverityLevel.TRIVIAL;
import static org.apache.http.HttpStatus.SC_OK;
import static org.hamcrest.CoreMatchers.equalTo;

import io.qameta.allure.*;
import io.qameta.allure.junit4.DisplayName;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

/*
Не требовался в задании но был очень полезен для отладки и разбора проблем с отчетом Allure
* */
@Epic("API Тесты")
@Feature("Проверяем доступность сервиса /api/v1/ping")
public class PingTest extends BaseTest {

    @Test
    @DisplayName("Проверяем ответ сервиса /api/v1/ping")
    @Description("Тест проверяет, что сервер доступен и корректно отвечает на ping-запрос.")
    @Severity(TRIVIAL)
    @Step("Проверяем ответ сервиса /api/v1/ping")
    public void ping() {
        service.ping().statusCode(SC_OK).body(equalTo("pong;"));
    }

    @Override
    @Before
    public void init() {}

    @Override
    @After
    public void tearDown() {}
}
