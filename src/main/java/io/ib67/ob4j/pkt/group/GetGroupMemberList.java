package io.ib67.ob4j.pkt.group;

import io.ib67.ob4j.pkt.OneBotPacket;

public class GetGroupMemberList extends OneBotPacket {
    public final long groupId;

    public GetGroupMemberList(long groupId) {
        super("get_group_member_list");
        this.groupId = groupId;
    }
}
