package io.ib67.ob4j.pkt.msg;

import io.ib67.ob4j.pkt.OneBotPacket;

public class GetMsg extends OneBotPacket {
    public final int messageId;

    public GetMsg(int messageId) {
        super("get_msg");
        this.messageId = messageId;
    }
}
