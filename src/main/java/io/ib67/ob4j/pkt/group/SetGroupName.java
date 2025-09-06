package io.ib67.ob4j.pkt.group;

import io.ib67.ob4j.pkt.OneBotPacket;

public class SetGroupName extends OneBotPacket {
    public final long groupId;
    public final String groupName;

    public SetGroupName(long groupId, String groupName) {
        super("set_group_name");
        this.groupId = groupId;
        this.groupName = groupName;
    }
}
