package io.ib67.ob4j.client;

import io.ib67.ob4j.event.OneBotEvent;
import io.ib67.ob4j.pkt.OneBotPacket;
import io.ib67.ob4j.pkt.resp.OneBotResponse;

import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;

public interface OneBotClient {
    <T> CompletableFuture<OneBotResponse<T>> send(OneBotPacket<T> packet);

    void registerListener(Consumer<OneBotEvent> eventHandler);
}
