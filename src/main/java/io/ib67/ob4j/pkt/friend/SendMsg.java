package io.ib67.ob4j.pkt.friend;

import io.ib67.ob4j.pkt.OneBotPacket;

public class SendMsg extends OneBotPacket {
    public final String messageType;
    public final long userId;
    public final long groupId;
    public final Object message;
    public final boolean autoEscape;

    public SendMsg(String messageType, long userId, long groupId, Object message, boolean autoEscape) {
        super("send_msg");
        this.messageType = messageType;
        this.userId = userId;
        this.groupId = groupId;
        this.message = message;
        this.autoEscape = autoEscape;
    }
}
