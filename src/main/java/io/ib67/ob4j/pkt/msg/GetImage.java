package io.ib67.ob4j.pkt.msg;

import io.ib67.ob4j.pkt.OneBotPacket;

public class GetImage extends OneBotPacket {
    public final String file;

    public GetImage(String file) {
        super("get_image");
        this.file = file;
    }
}
