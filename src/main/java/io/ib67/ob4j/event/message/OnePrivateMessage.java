package io.ib67.ob4j.event.message;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonValue;
import io.ib67.ob4j.event.MessageEvent;
import io.ib67.ob4j.event.MessageSender;
import io.ib67.ob4j.event.Sex;
import io.ib67.ob4j.message.MessageComponent;
import lombok.Builder;
import lombok.Getter;

import java.util.List;

@Getter
public class OnePrivateMessage extends MessageEvent<OnePrivateMessage.PrivateMessageSender> {
    protected final SubType subType;
    protected final PrivateMessageSender sender;

    @Builder
    protected OnePrivateMessage(long time, long selfId, List<MessageComponent> message, String rawMessage, int font, long userId, int messageId, SubType subType, PrivateMessageSender sender) {
        super(time, selfId, "private", message, rawMessage, font, userId, messageId);
        this.subType = subType;
        this.sender = sender;
    }


    /**
     * 消息子类型，如果是好友则是 friend，如果是群临时会话则是 group
     */
    public enum SubType {
        FRIEND, GROUP, OTHER;
        @JsonValue
        public String toSubType() {
            return this.name().toLowerCase();
        }
    }

    /**
     * 需要注意的是，sender 中的各字段是尽最大努力提供的，也就是说，不保证每个字段都一定存在，也不保证存在的字段都是完全正确的（缓存可能过期）。
     */
    public record PrivateMessageSender(
            long userId,
            @JsonProperty("nickname")
            String nickName,
            Sex sex,
            int age
    ) implements MessageSender {
    }
}
