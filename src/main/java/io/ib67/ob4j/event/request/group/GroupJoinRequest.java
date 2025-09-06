package io.ib67.ob4j.event.request.group;

import com.fasterxml.jackson.annotation.JsonValue;
import io.ib67.ob4j.event.notice.GroupEvent;
import io.ib67.ob4j.event.RequestEvent;
import lombok.Builder;
import lombok.Getter;

import java.util.Locale;

@Getter
public class GroupJoinRequest extends RequestEvent implements GroupEvent {
    protected final SubType subType;
    protected final long groupId;
    protected final long userId;
    protected final String comment;
    protected final String flag;
    @Builder
    protected GroupJoinRequest(long time, long selfId, SubType subType, long groupId, long userId, String comment, String flag) {
        super(time, selfId, "group");
        this.subType = subType;
        this.groupId = groupId;
        this.userId = userId;
        this.comment = comment;
        this.flag = flag;
    }

    public enum SubType {
        ADD, INVITE;

        @Override
        @JsonValue
        public String toString() {
            return name().toLowerCase(Locale.ROOT);
        }
    }
}
