package io.ib67.ob4j.event;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import io.ib67.ob4j.event.message.OneGroupMessage;
import io.ib67.ob4j.event.message.OnePrivateMessage;
import io.ib67.ob4j.message.MessageComponent;
import lombok.Getter;

import java.util.List;
@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.PROPERTY,
        property = "message_type"
)
@JsonSubTypes({
    @JsonSubTypes.Type(value= OneGroupMessage.class, name = "group"),
    @JsonSubTypes.Type(value= OnePrivateMessage.class, name = "private")
})
@Getter
public abstract class MessageEvent<S extends MessageSender> extends OneBotEvent {
    protected final String messageType;
    protected final List<MessageComponent> message;
    protected final String rawMessage;
    protected final int font;
    protected final long userId;
    protected final int messageId;
    public MessageEvent(long time, long selfId, String messageType, List<MessageComponent> message, String rawMessage, int font, long userId, int messageId) {
        super(time, selfId, "message");
        this.messageType = messageType;
        this.message = message;
        this.rawMessage = rawMessage;
        this.font = font;
        this.userId = userId;
        this.messageId = messageId;
    }
}
