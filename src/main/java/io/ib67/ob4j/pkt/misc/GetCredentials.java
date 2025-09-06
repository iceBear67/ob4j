package io.ib67.ob4j.pkt.misc;

import io.ib67.ob4j.pkt.OneBotPacket;

public class GetCredentials extends OneBotPacket {
    public final String domain;

    public GetCredentials(String domain) {
        super("get_credentials");
        this.domain = domain;
    }
}
