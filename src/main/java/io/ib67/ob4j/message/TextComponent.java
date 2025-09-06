package io.ib67.ob4j.message;

import lombok.Builder;
import lombok.With;

@With
@Builder
public
record TextComponent(String text) implements MessageComponent {
}
