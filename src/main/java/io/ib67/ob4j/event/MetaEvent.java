package io.ib67.ob4j.event;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import io.ib67.ob4j.event.meta.HeartbeatMetaEvent;
import io.ib67.ob4j.event.meta.LifecycleMetaEvent;
import io.ib67.ob4j.event.request.friend.FriendAddRequest;
import io.ib67.ob4j.event.request.group.GroupJoinRequest;

@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.PROPERTY,
        property = "meta_event_type"
)
@JsonSubTypes({
        @JsonSubTypes.Type(value = HeartbeatMetaEvent.class, name = "heartbeat"),
        @JsonSubTypes.Type(value = LifecycleMetaEvent.class, name = "lifecycle"),
})
public class MetaEvent extends OneBotEvent {
    protected final String metaEventType;
    public MetaEvent(long time, long selfId, String metaEventType) {
        super(time, selfId, "meta_event");
        this.metaEventType = metaEventType;
    }
}
