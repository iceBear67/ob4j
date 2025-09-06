package io.ib67.ob4j.client;

import java.util.Objects;

public record ClientInfo(
        String accessToken,
        String baseUrl
) {
    public ClientInfo {
        Objects.requireNonNull(baseUrl);
        if (!baseUrl.endsWith("/")) {
            baseUrl = baseUrl + "/";
        }
    }
}
