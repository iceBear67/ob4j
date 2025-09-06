package io.ib67.ob4j.message;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Builder;
import lombok.With;
import org.jetbrains.annotations.Nullable;

@With
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public
record AnonymousComponent(
        @Nullable String ignore // out
) implements MessageComponent {
}
