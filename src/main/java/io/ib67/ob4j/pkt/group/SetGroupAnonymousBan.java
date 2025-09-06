package io.ib67.ob4j.pkt.group;

import io.ib67.ob4j.pkt.OneBotPacket;

public class SetGroupAnonymousBan extends OneBotPacket {
    public final long groupId;
    public final Object anonymous;
    public final String anonymousFlag;
    public final String flag;
    public final int duration;

    public SetGroupAnonymousBan(long groupId, Object anonymous, String anonymousFlag, String flag, int duration) {
        super("set_group_anonymous_ban");
        this.groupId = groupId;
        this.anonymous = anonymous;
        this.anonymousFlag = anonymousFlag;
        this.flag = flag;
        this.duration = duration;
    }
}
