package io.ib67.ob4j.event;

import com.fasterxml.jackson.annotation.JsonValue;

public enum Sex {
    MALE, FEMALE, WOMAN;

    @JsonValue
    public String toSex() {
        return name().toLowerCase();
    }
}
