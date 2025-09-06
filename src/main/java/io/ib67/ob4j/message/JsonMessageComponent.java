package io.ib67.ob4j.message;

import lombok.Builder;
import lombok.With;

/**
 * @param data in/out
 */
@With
@Builder
public
record JsonMessageComponent(String data) implements MessageComponent {
}
