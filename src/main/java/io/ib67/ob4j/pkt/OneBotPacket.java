package io.ib67.ob4j.pkt;

import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.type.TypeFactory;
import io.ib67.ob4j.pkt.resp.OneBotResponse;
import lombok.Getter;
import lombok.Setter;

@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.EXTERNAL_PROPERTY,
        property = "action"
)
@Getter
@Setter
public abstract class OneBotPacket<T> {
    protected final String action;
    protected int echo;

    protected OneBotPacket(String action) {
        this.action = action;
    }

    public JavaType getResponseType() {
        return null; //todo add impl
    }
}
