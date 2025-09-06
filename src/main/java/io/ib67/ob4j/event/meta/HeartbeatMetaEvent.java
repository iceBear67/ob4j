package io.ib67.ob4j.event.meta;

import io.ib67.ob4j.BotStatus;
import io.ib67.ob4j.event.MetaEvent;
import lombok.Builder;
import lombok.Getter;

@Getter
public class HeartbeatMetaEvent extends MetaEvent {
    protected final BotStatus status;
    protected final long interval;
    @Builder
    protected HeartbeatMetaEvent(long time, long selfId, BotStatus   status, long interval) {
        super(time, selfId, "heartbeat");
        this.status = status;
        this.interval = interval;
    }
}
