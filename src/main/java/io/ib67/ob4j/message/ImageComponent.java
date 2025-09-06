package io.ib67.ob4j.message;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Builder;
import lombok.With;
import org.jetbrains.annotations.Nullable;

/**
 *
 * @param file,   // in / out
 * @param flash,  // in out
 * @param url,    // in
 * @param cache,  // out
 * @param proxy,  // out
 * @param timeout // out
 */
@With
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public
record ImageComponent(
        String file, // in / out
        @Nullable String flash, // in out
        String url, // in
        @Nullable String cache, // out
        @Nullable String proxy, // out
        Long timeout // out
) implements MessageComponent {
}
