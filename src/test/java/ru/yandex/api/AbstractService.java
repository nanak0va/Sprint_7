package ru.yandex.api;

import static io.restassured.RestAssured.given;

import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import java.util.Map;

public abstract class AbstractService {

    private final String baseURI;
    private final String contentType;

    public AbstractService(String baseURI, String contentType) {
        this.baseURI = baseURI;
        this.contentType = contentType;
    }

    public RequestSpecification getRequestSpec() {
        return given().baseUri(baseURI).contentType(contentType).accept(contentType);
    }

    public Response request(Method method, Object body, String url) {
        return getRequestSpec().when().body(body).request(method, url);
    }

    public Response request(Method method, Map<String, String> params, String url) {
        return getRequestSpec().params(Map.copyOf(params)).when().request(method, url);
    }

    public Response post(String url, Object body) {
        return request(Method.POST, body, url);
    }

    public Response get(String url, Map<String, String> params) {
        return request(Method.GET, params, url);
    }

    public Response get(String url) {
        return get(url, Map.of());
    }

    public Response delete(String url, Map<String, String> params) {
        return request(Method.DELETE, params, url);
    }
}
