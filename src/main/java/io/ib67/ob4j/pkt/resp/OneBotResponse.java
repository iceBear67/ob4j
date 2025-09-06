package io.ib67.ob4j.pkt.resp;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.type.TypeFactory;

import java.util.HashMap;

public record OneBotResponse<T>(
        String status,
        @JsonProperty("retcode")
        int retCode,
        T data
) {
    public static final JavaType DEFAULT_RESPONSE_TYPE = TypeFactory.defaultInstance()
            .constructParametricType(
                    OneBotResponse.class, TypeFactory.defaultInstance()
                            .constructMapType(HashMap.class, String.class, Object.class));

}
