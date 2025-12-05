package ru.yandex.api;

public enum Endpoints {
    COURIER_CREATE("/api/v1/courier"),
    COURIER_LOGIN("/api/v1/courier/login"),
    COURIER_DELETE("/api/v1/courier/:id"),
    ORDERS("/api/v1/orders"),
    PING("/api/v1/ping");

    private final String path;

    Endpoints(String path) {
        this.path = path;
    }

    public String getPath() {
        return path;
    }

    public String getPathWithId(String id) {
        return path.replace(":id", id);
    }
}
