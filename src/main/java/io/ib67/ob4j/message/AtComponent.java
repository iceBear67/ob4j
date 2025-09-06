package io.ib67.ob4j.message;

import lombok.Builder;
import lombok.With;

/**
 * @param qq in/out
 */
@With
@Builder
public
record AtComponent(String qq) implements MessageComponent {
}
