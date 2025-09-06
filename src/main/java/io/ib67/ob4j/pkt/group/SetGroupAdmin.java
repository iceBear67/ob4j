package io.ib67.ob4j.pkt.group;

import io.ib67.ob4j.pkt.OneBotPacket;

public class SetGroupAdmin extends OneBotPacket {
    public final long groupId;
    public final long userId;
    public final boolean enable;

    public SetGroupAdmin(long groupId, long userId, boolean enable) {
        super("set_group_admin");
        this.groupId = groupId;
        this.userId = userId;
        this.enable = enable;
    }
}
