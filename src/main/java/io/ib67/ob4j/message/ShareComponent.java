package io.ib67.ob4j.message;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Builder;
import lombok.With;

/**
 * All are in/out
 */
@With
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public
record ShareComponent(
        String url,
        String title,
        String content,
        String image
) implements MessageComponent {
}
