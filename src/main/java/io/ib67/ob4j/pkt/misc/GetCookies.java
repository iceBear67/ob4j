package io.ib67.ob4j.pkt.misc;

import io.ib67.ob4j.pkt.OneBotPacket;

public class GetCookies extends OneBotPacket {
    public final String domain;

    public GetCookies(String domain) {
        super("get_cookies");
        this.domain = domain;
    }
}
