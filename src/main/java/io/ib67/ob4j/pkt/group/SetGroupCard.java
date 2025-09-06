package io.ib67.ob4j.pkt.group;

import io.ib67.ob4j.pkt.OneBotPacket;

public class SetGroupCard extends OneBotPacket {
    public final long groupId;
    public final long userId;
    public final String card;

    public SetGroupCard(long groupId, long userId, String card) {
        super("set_group_card");
        this.groupId = groupId;
        this.userId = userId;
        this.card = card;
    }
}
