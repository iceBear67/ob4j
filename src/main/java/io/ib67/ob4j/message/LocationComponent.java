package io.ib67.ob4j.message;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Builder;
import lombok.With;
import org.jetbrains.annotations.Nullable;

/**
 * All are in/out
 */
@With
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public
record LocationComponent(
        String lat,
        String lon,
        @Nullable String title,
        @Nullable String content
) implements MessageComponent {
}
