package io.ib67.ob4j.pkt.misc;

import io.ib67.ob4j.pkt.OneBotPacket;

public class GetCsrfToken extends OneBotPacket {
    public GetCsrfToken() {
        super("get_csrf_token");
    }
}
