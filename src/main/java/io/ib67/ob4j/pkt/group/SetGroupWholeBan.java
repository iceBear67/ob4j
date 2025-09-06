package io.ib67.ob4j.pkt.group;

import io.ib67.ob4j.pkt.OneBotPacket;

public class SetGroupWholeBan extends OneBotPacket {
    public final long groupId;
    public final boolean enable;

    public SetGroupWholeBan(long groupId, boolean enable) {
        super("set_group_whole_ban");
        this.groupId = groupId;
        this.enable = enable;
    }
}
