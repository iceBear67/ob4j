package io.ib67.ob4j.event.notice.group;

import com.fasterxml.jackson.annotation.JsonValue;
import io.ib67.ob4j.event.notice.GroupEvent;
import io.ib67.ob4j.event.NoticeEvent;
import lombok.Builder;
import lombok.Getter;

@Getter
public class GroupNotifyNotice extends NoticeEvent implements GroupEvent {
    protected final SubType subType;
    protected final long groupId;
    protected final long userId;
    protected final long targetId;
    protected final HonorType honorType;

    @Builder
    protected GroupNotifyNotice(long time, long selfId, SubType subType, long groupId, long userId, long targetId, HonorType honorType) {
        super(time, selfId, "notify");
        this.subType = subType;
        this.groupId = groupId;
        this.userId = userId;
        this.targetId = targetId;
        this.honorType = honorType;
    }

    public enum HonorType {
        TALKATIVE, PERFORMER, EMOTION;

        @Override
        @JsonValue
        public String toString() {
            return name().toLowerCase();
        }
    }

    public enum SubType {
        POKE, LUCKY_KING, HONOR;

        @Override
        @JsonValue
        public String toString() {
            return name().toLowerCase();
        }
    }
}
