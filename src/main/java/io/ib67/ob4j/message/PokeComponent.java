package io.ib67.ob4j.message;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Builder;
import lombok.With;

/**
 *
 * @param type, // in / out
 * @param id,   // in / out
 * @param name  // in
 */
@With
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public
record PokeComponent(
        String type, // in / out
        String id, // in / out
        String name // in
) implements MessageComponent {
}
