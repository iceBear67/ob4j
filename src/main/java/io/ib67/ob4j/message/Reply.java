package io.ib67.ob4j.message;

import lombok.Builder;
import lombok.With;

/**
 * @param id in/out
 */
@With
@Builder
public
record Reply(String id) implements MessageComponent {
}
