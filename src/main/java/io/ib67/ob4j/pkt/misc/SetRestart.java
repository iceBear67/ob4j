package io.ib67.ob4j.pkt.misc;

import io.ib67.ob4j.pkt.OneBotPacket;

public class SetRestart extends OneBotPacket {
    public final int delay;

    public SetRestart(int delay) {
        super("set_restart");
        this.delay = delay;
    }
}
