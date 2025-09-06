package io.ib67.ob4j.client;

import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.ib67.ob4j.event.OneBotEvent;
import io.ib67.ob4j.pkt.OneBotPacket;
import io.ib67.ob4j.pkt.resp.OneBotResponse;
import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;

import java.net.http.WebSocket;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionStage;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Consumer;

public class WSOneBotClient implements OneBotClient, WebSocket.Listener {
    protected final AtomicInteger counter = new AtomicInteger();
    protected final Map<Integer, WaitingRequest<?>> pendingRequests = new ConcurrentHashMap<>();
    protected final WebSocket channelSend;
    protected final ObjectMapper objectMapper;

    public WSOneBotClient(WebSocket channelSend, ObjectMapper objectMapper){
        this.channelSend = Objects.requireNonNull(channelSend);
        this.objectMapper = Objects.requireNonNull(objectMapper);
    }

    @SneakyThrows
    @Override
    public <T> CompletableFuture<OneBotResponse<T>> send(OneBotPacket<T> packet) {
        var id = counter.getAndIncrement();
        packet.setEcho(id);
        var payload = objectMapper.writeValueAsString(packet);
        channelSend.sendText(payload, true);
        var f = new CompletableFuture<OneBotResponse<T>>();
        pendingRequests.put(id, new WaitingRequest<>(packet.getResponseType(), f));
        return f;
    }

    @Override
    public void registerListener(Consumer<OneBotEvent> eventHandler) {

    }

    @Override
    public CompletionStage<?> onText(WebSocket webSocket, CharSequence data, boolean last) {
        return WebSocket.Listener.super.onText(webSocket, data, last);
    }

    record WaitingRequest<T>(
            JavaType type,
            CompletableFuture<OneBotResponse<T>> response
    ) {}
}
