package io.ib67.ob4j.event.notice.group;

import com.fasterxml.jackson.annotation.JsonValue;
import io.ib67.ob4j.event.notice.GroupEvent;
import io.ib67.ob4j.event.NoticeEvent;
import lombok.Builder;
import lombok.Getter;

@Getter
public class GroupMuteNotice extends NoticeEvent implements GroupEvent {
    protected final long groupId;
    protected final long operatorId;
    protected final long userId;
    /**
     * unit: second
     */
    protected final long duration;
    @Builder
    protected GroupMuteNotice(long time, long selfId, long groupId, long operatorId, long userId, long duration) {
        super(time, selfId, "group_ban");
        this.groupId = groupId;
        this.operatorId = operatorId;
        this.userId = userId;
        this.duration = duration;
    }
    public enum SubType {
        BAN,LIFE_BAN;

        @Override
        @JsonValue
        public String toString() {
            return name().toLowerCase();
        }
    }
}
