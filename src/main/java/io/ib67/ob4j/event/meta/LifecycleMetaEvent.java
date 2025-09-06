package io.ib67.ob4j.event.meta;

import com.fasterxml.jackson.annotation.JsonValue;
import io.ib67.ob4j.event.MetaEvent;
import lombok.Builder;
import lombok.Getter;

import java.util.Locale;

/**
 * 注意，目前生命周期元事件中，只有 HTTP POST 的情况下可以收到 enable 和 disable，只有正向 WebSocket 和反向 WebSocket 可以收到 connect。
 */
@Getter
public class LifecycleMetaEvent extends MetaEvent {
    protected final SubType subType;
    @Builder
    protected LifecycleMetaEvent(long time, long selfId, SubType subType) {
        super(time, selfId, "lifecycle");
        this.subType = subType;
    }

    public enum SubType {
        ENABLE, DISABLE, CONNECT;
        @Override
        @JsonValue
        public String toString() {
            return name().toLowerCase(Locale.ROOT);
        }
    }
}
