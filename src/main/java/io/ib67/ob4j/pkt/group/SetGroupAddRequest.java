package io.ib67.ob4j.pkt.group;

import io.ib67.ob4j.pkt.OneBotPacket;

public class SetGroupAddRequest extends OneBotPacket {
    public final String flag;
    public final String subType;
    public final String type;
    public final boolean approve;
    public final String reason;

    public SetGroupAddRequest(String flag, String subType, String type, boolean approve, String reason) {
        super("set_group_add_request");
        this.flag = flag;
        this.subType = subType;
        this.type = type;
        this.approve = approve;
        this.reason = reason;
    }
}
