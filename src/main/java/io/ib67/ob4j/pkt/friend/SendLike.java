package io.ib67.ob4j.pkt.friend;

import io.ib67.ob4j.pkt.OneBotPacket;

public class SendLike extends OneBotPacket {
    public final long userId;
    public final int times;

    public SendLike(long userId, int times) {
        super("send_like");
        this.userId = userId;
        this.times = times;
    }
}
