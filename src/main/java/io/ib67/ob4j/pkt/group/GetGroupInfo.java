package io.ib67.ob4j.pkt.group;

import io.ib67.ob4j.pkt.OneBotPacket;

public class GetGroupInfo extends OneBotPacket {
    public final long groupId;
    public final boolean noCache;

    public GetGroupInfo(long group_id, boolean noCache) {
        super("get_group_info");
        this.groupId = group_id;
        this.noCache = noCache;
    }
}
