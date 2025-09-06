package io.ib67.ob4j.pkt.group;

import io.ib67.ob4j.pkt.OneBotPacket;

public class SendGroupMsg extends OneBotPacket {
    public final long groupId;
    public final Object message;
    public final boolean autoEscape;

    public SendGroupMsg(long groupId, Object message, boolean autoEscape) {
        super("send_group_msg");
        this.groupId = groupId;
        this.message = message;
        this.autoEscape = autoEscape;
    }
}
