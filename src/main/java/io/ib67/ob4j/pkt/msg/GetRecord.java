package io.ib67.ob4j.pkt.msg;

import io.ib67.ob4j.pkt.OneBotPacket;

public class GetRecord extends OneBotPacket {
    public final String file;
    public final String outFormat;

    public GetRecord(String file, String outFormat) {
        super("get_record");
        this.file = file;
        this.outFormat = outFormat;
    }
}
