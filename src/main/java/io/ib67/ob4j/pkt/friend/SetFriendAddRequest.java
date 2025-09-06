package io.ib67.ob4j.pkt.friend;

import io.ib67.ob4j.pkt.OneBotPacket;

public class SetFriendAddRequest extends OneBotPacket {
    public final String flag;
    public final boolean approve;
    public final String remark;

    public SetFriendAddRequest(String flag, boolean approve, String remark) {
        super("set_friend_add_request");
        this.flag = flag;
        this.approve = approve;
        this.remark = remark;
    }
}
