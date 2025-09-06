package io.ib67.ob4j.pkt.friend;

import io.ib67.ob4j.pkt.OneBotPacket;

public class SendPrivateMsg extends OneBotPacket {
    public final long userId;
    public final Object message;
    public final boolean autoEscape;

    public SendPrivateMsg(long userId, Object message, boolean autoEscape) {
        super("send_private_msg");
        this.userId = userId;
        this.message = message;
        this.autoEscape = autoEscape;
    }
}
