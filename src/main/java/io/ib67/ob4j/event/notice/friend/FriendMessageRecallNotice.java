package io.ib67.ob4j.event.notice.friend;

import io.ib67.ob4j.event.NoticeEvent;
import io.ib67.ob4j.event.notice.FriendNotice;
import lombok.Builder;
import lombok.Getter;

@Getter
public class FriendMessageRecallNotice extends NoticeEvent implements FriendNotice {
    protected final long userId;
    protected final long messageId;
    @Builder
    protected FriendMessageRecallNotice(long time, long selfId, long userId, long messageId) {
        super(time, selfId, "friend_recall");
        this.userId = userId;
        this.messageId = messageId;
    }
}
