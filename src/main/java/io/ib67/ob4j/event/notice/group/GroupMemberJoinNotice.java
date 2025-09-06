package io.ib67.ob4j.event.notice.group;

import com.fasterxml.jackson.annotation.JsonValue;
import io.ib67.ob4j.event.notice.GroupEvent;
import io.ib67.ob4j.event.NoticeEvent;
import lombok.Builder;
import lombok.Getter;

@Getter
public class GroupMemberJoinNotice extends NoticeEvent implements GroupEvent {
    protected final SubType subType;
    protected final long groupId;
    protected final long operatorId;
    protected final long userId;

    @Builder
    public GroupMemberJoinNotice(long time, long selfId, SubType subType, long groupId, long operatorId, long userId) {
        super(time, selfId, "group_increase");
        this.subType = subType;
        this.groupId = groupId;
        this.operatorId = operatorId;
        this.userId = userId;
    }

    public enum SubType {
        APPROVE, INVITE;

        @Override
        @JsonValue
        public String toString() {
            return name().toLowerCase();
        }
    }
}
