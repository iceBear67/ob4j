package io.ib67.ob4j.pkt.group;

import io.ib67.ob4j.pkt.OneBotPacket;

public class GetGroupList extends OneBotPacket {
    public GetGroupList() {
        super("get_group_list");
    }
}
