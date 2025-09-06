package io.ib67.ob4j.pkt.friend;

import io.ib67.ob4j.pkt.OneBotPacket;

public class GetStrangerInfo extends OneBotPacket {
    public final long userId;
    public final boolean noCache;

    public GetStrangerInfo(long userId, boolean noCache) {
        super("get_stranger_info");
        this.userId = userId;
        this.noCache = noCache;
    }
}
