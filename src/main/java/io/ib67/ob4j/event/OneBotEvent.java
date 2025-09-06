package io.ib67.ob4j.event;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.fasterxml.jackson.annotation.JsonValue;
import lombok.AllArgsConstructor;
import lombok.Data;

@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.PROPERTY,
        property = "post_type"
)
@JsonSubTypes({
        @JsonSubTypes.Type(MessageEvent.class),
        @JsonSubTypes.Type(MetaEvent.class),
        @JsonSubTypes.Type(NoticeEvent.class),
        @JsonSubTypes.Type(RequestEvent.class),
})
@AllArgsConstructor
@Data
public abstract class OneBotEvent {
    protected final long time;
    protected final long selfId;
    protected final String postType;

    public enum Type {
        MESSAGE;

        @JsonValue
        public String toPostType(){
            return this.name().toLowerCase();
        }
    }
}
