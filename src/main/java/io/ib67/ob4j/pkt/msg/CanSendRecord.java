package io.ib67.ob4j.pkt.msg;

import io.ib67.ob4j.pkt.OneBotPacket;

public class CanSendRecord extends OneBotPacket {
    public CanSendRecord() {
        super("can_send_record");
    }
}
