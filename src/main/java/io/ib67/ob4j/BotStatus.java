package io.ib67.ob4j;

import com.fasterxml.jackson.annotation.JsonAnySetter;

import java.util.Map;

public record BotStatus(
        boolean online,
        boolean good,
        @JsonAnySetter
        Map<String, Object> extra
) {
}
