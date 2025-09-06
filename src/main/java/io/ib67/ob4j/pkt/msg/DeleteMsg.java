package io.ib67.ob4j.pkt.msg;

import io.ib67.ob4j.pkt.OneBotPacket;

public class DeleteMsg extends OneBotPacket {
    public final int messageId;

    public DeleteMsg(int messageId) {
        super("delete_msg");
        this.messageId = messageId;
    }
}
