package io.ib67.ob4j.pkt.misc;

import io.ib67.ob4j.pkt.OneBotPacket;

public class GetVersionInfo extends OneBotPacket {
    public GetVersionInfo() {
        super("get_version_info");
    }
}
