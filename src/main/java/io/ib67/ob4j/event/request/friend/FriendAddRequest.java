package io.ib67.ob4j.event.request.friend;

import io.ib67.ob4j.event.RequestEvent;
import lombok.Builder;
import lombok.Getter;

@Getter
public class FriendAddRequest extends RequestEvent {
    protected final long userId;
    protected final String comment;
    protected final String flag;

    @Builder
    protected FriendAddRequest(long time, long selfId, long userId, String comment, String flag) {
        super(time, selfId, "friend");
        this.userId = userId;
        this.comment = comment;
        this.flag = flag;
    }
}
