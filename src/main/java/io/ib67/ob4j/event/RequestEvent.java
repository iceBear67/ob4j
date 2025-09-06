package io.ib67.ob4j.event;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import io.ib67.ob4j.event.request.friend.FriendAddRequest;
import io.ib67.ob4j.event.request.group.GroupJoinRequest;
import lombok.Getter;

@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.PROPERTY,
        property = "request_type"
)
@JsonSubTypes({
        @JsonSubTypes.Type(value = FriendAddRequest.class, name = "friend"),
        @JsonSubTypes.Type(value = GroupJoinRequest.class, name = "group"),
})
@Getter
public class RequestEvent extends OneBotEvent {
    protected final String requestType;

    public RequestEvent(long time, long selfId, String requestType) {
        super(time, selfId, "request");
        this.requestType = requestType;
    }
}
