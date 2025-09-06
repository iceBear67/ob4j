package io.ib67.ob4j.event.notice.friend;

import io.ib67.ob4j.event.NoticeEvent;
import io.ib67.ob4j.event.notice.FriendNotice;
import lombok.Builder;
import lombok.Getter;

@Getter
public class FriendAddNotice extends NoticeEvent implements FriendNotice {
    protected final long userId;

    @Builder
    protected FriendAddNotice(long time, long selfId, long userId) {
        super(time, selfId, "friend_add");
        this.userId = userId;
    }
}
