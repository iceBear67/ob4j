package io.ib67.ob4j.pkt.msg;

import io.ib67.ob4j.pkt.OneBotPacket;

public class GetForwardMsg extends OneBotPacket {
    public final String id;

    public GetForwardMsg(String id) {
        super("get_forward_msg");
        this.id = id;
    }
}
