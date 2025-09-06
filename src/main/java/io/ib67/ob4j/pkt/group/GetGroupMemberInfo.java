package io.ib67.ob4j.pkt.group;

import io.ib67.ob4j.pkt.OneBotPacket;

public class GetGroupMemberInfo extends OneBotPacket {
    public final long groupId;
    public final long userId;
    public final boolean noCache;

    public GetGroupMemberInfo(long groupId, long userId, boolean noCache) {
        super("get_group_member_info");
        this.groupId = groupId;
        this.userId = userId;
        this.noCache = noCache;
    }
}
