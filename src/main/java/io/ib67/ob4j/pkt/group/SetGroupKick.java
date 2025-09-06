package io.ib67.ob4j.pkt.group;

import io.ib67.ob4j.pkt.OneBotPacket;

public class SetGroupKick extends OneBotPacket {
    public final long groupId;
    public final long userId;
    public final boolean rejectAddRequest;

    public SetGroupKick(long groupId, long userId, boolean rejectAddRequest) {
        super("set_group_kick");
        this.groupId = groupId;
        this.userId = userId;
        this.rejectAddRequest = rejectAddRequest;
    }
}
