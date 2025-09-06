package io.ib67.ob4j.event.message;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonValue;
import io.ib67.ob4j.event.notice.GroupEvent;
import io.ib67.ob4j.event.MessageEvent;
import io.ib67.ob4j.event.MessageSender;
import io.ib67.ob4j.event.Sex;
import io.ib67.ob4j.message.MessageComponent;
import lombok.Builder;
import lombok.Getter;

import java.util.List;
import java.util.Locale;

@Getter
public class OneGroupMessage extends MessageEvent<OneGroupMessage.GroupSender> implements GroupEvent {
    protected final SubType subType;
    protected final long groupId;
    protected final Anonymous anonymous;
    protected final GroupSender sender;

    @Builder
    protected OneGroupMessage(long time, long selfId, List<MessageComponent> message, String rawMessage, int font, long userId, int messageId, SubType subType, long groupId, Anonymous anonymous, GroupSender sender) {
        super(time, selfId, "group", message, rawMessage, font, userId, messageId);
        this.subType = subType;
        this.groupId = groupId;
        this.anonymous = anonymous;
        this.sender = sender;
    }


    /**
     * 需要注意的是，sender 中的各字段是尽最大努力提供的，也就是说，不保证每个字段都一定存在，也不保证存在的字段都是完全正确的（缓存可能过期）。尤其对于匿名消息，此字段不具有参考价值。
     */
    public record GroupSender(
            long userId,
            @JsonProperty("nickname")
            String nickName,
            String card,
            Sex sex,
            int age,
            String area,
            String level,
            Role role,
            String title
    ) implements MessageSender {
        public enum Role {
            OWNER, ADMIN, MEMBER;

            @Override
            @JsonValue
            public String toString() {
                return name().toLowerCase(Locale.ROOT);
            }
        }
    }


    public record Anonymous(
            long id,
            String name,
            String flag
    ) {
    }

    public enum SubType {
        NORMAL, ANONYMOUS, NOTICE;

        @Override
        @JsonValue
        public String toString() {
            return name().toLowerCase(Locale.ROOT);
        }
    }
}
