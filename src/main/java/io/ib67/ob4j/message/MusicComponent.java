package io.ib67.ob4j.message;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonValue;
import lombok.Builder;
import lombok.With;

/**
 * all are out.
 * When type is _CUSTOM, you should leave the field `id` to be null and use remaining fields instead.
 * See their spec: https://github.com/botuniverse/onebot-11/blob/master/message/segment.md#%E9%9F%B3%E4%B9%90%E8%87%AA%E5%AE%9A%E4%B9%89%E5%88%86%E4%BA%AB-
 */
@With
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public
record MusicComponent(
        Type type,
        String id,

        String url,
        String audio,
        String title,
        String content,
        String image
) implements MessageComponent {
    public enum Type {
        _QQ, _163, _XM, _CUSTOM;

        @Override
        @JsonValue
        public String toString() {
            return name().substring(1).toLowerCase();
        }
    }
}
