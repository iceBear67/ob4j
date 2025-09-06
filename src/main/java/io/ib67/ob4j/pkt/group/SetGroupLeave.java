package io.ib67.ob4j.pkt.group;

import io.ib67.ob4j.pkt.OneBotPacket;

public class SetGroupLeave extends OneBotPacket {
    public final long groupId;
    public final boolean isDismiss;

    public SetGroupLeave(long groupId, boolean isDismiss) {
        super("set_group_leave");
        this.groupId = groupId;
        this.isDismiss = isDismiss;
    }
}
