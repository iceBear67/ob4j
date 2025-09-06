package io.ib67.ob4j.message;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonValue;
import lombok.Builder;
import lombok.With;

/**
 * All are in/out
 */
@With
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public
record ContactComponent(
        Type type,
        String id
) implements MessageComponent {
    public enum Type {
        QQ, GROUP;

        @Override
        @JsonValue
        public String toString() {
            return name().toLowerCase();
        }
    }
}
