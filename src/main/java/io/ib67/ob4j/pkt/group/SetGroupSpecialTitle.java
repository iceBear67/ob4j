package io.ib67.ob4j.pkt.group;

import io.ib67.ob4j.pkt.OneBotPacket;

public class SetGroupSpecialTitle extends OneBotPacket {
    public final long groupId;
    public final long userId;
    public final String specialTitle;
    public final int duration;

    public SetGroupSpecialTitle(long groupId, long userId, String specialTitle, int duration) {
        super("set_group_special_title");
        this.groupId = groupId;
        this.userId = userId;
        this.specialTitle = specialTitle;
        this.duration = duration;
    }
}
