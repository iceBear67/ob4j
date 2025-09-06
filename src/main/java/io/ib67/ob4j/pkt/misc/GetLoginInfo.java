package io.ib67.ob4j.pkt.misc;

import io.ib67.ob4j.pkt.OneBotPacket;

public class GetLoginInfo extends OneBotPacket {
    public GetLoginInfo() {
        super("get_login_info");
    }
}
