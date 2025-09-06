package io.ib67.ob4j.event.notice.group;

import com.fasterxml.jackson.annotation.JsonValue;
import io.ib67.ob4j.event.notice.GroupEvent;
import io.ib67.ob4j.event.NoticeEvent;
import lombok.Builder;
import lombok.Getter;

import java.util.Locale;


@Getter
public class GroupAdminChangeNotice extends NoticeEvent implements GroupEvent {
    protected final SubType subType;
    protected final long groupId;
    protected final long userId;

    @Builder
    protected GroupAdminChangeNotice(long time, long selfId, SubType subType, long groupId, long userId) {
        super(time, selfId, "group_admin");
        this.subType = subType;
        this.groupId = groupId;
        this.userId = userId;
    }

    public enum SubType {
        SET, UNSET;

        @Override
        @JsonValue
        public String toString() {
            return name().toLowerCase(Locale.ROOT);
        }
    }
}
