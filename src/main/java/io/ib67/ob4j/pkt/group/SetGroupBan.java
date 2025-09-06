package io.ib67.ob4j.pkt.group;

import io.ib67.ob4j.pkt.OneBotPacket;

public class SetGroupBan extends OneBotPacket {
    public final long groupId;
    public final long userId;
    public final int duration;

    public SetGroupBan(long groupId, long userId, int duration) {
        super("set_group_ban");
        this.groupId = groupId;
        this.userId = userId;
        this.duration = duration;
    }
}
