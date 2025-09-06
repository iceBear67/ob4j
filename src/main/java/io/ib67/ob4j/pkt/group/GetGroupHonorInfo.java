package io.ib67.ob4j.pkt.group;

import io.ib67.ob4j.pkt.OneBotPacket;

public class GetGroupHonorInfo extends OneBotPacket {
    public final long group_id;
    public final String type;

    public GetGroupHonorInfo(long group_id, String type) {
        super("get_group_honor_info");
        this.group_id = group_id;
        this.type = type;
    }
}
