package io.ib67.ob4j.event.notice.group;

import io.ib67.ob4j.event.notice.GroupEvent;
import io.ib67.ob4j.event.NoticeEvent;
import lombok.Builder;
import lombok.Getter;

@Getter
public class GroupMessageRecallNotice extends NoticeEvent implements GroupEvent {
    protected final long groupId;
    protected final long userId;
    protected final long operatorId;
    protected final long messageId;

    @Builder
    protected GroupMessageRecallNotice(long time, long selfId, long groupId, long userId, long operatorId, long messageId) {
        super(time, selfId, "group_recall");
        this.groupId = groupId;
        this.userId = userId;
        this.operatorId = operatorId;
        this.messageId = messageId;
    }
}
