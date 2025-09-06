package io.ib67.ob4j.pkt.group;

import io.ib67.ob4j.pkt.OneBotPacket;

public class SetGroupAnonymous extends OneBotPacket {
    public final long groupId;
    public final boolean enable;

    public SetGroupAnonymous(long groupId, boolean enable) {
        super("set_group_anonymous");
        this.groupId = groupId;
        this.enable = enable;
    }
}
