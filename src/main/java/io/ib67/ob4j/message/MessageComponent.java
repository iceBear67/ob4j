package io.ib67.ob4j.message;

import com.fasterxml.jackson.annotation.*;

/**
 * 组件特地使用了数字包装类型是为了通过使用 null 表示该字段不存在。
 * 傻逼 ob
 */
@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.EXTERNAL_PROPERTY,
        property = "type"
)
@JsonSubTypes({
        @JsonSubTypes.Type(value = TextComponent.class, name = "text"),
        @JsonSubTypes.Type(value = FaceEmojiComponent.class, name = "face"),
        @JsonSubTypes.Type(value = ImageComponent.class, name = "image"),
        @JsonSubTypes.Type(value = RecordComponent.class, name = "record"),
        @JsonSubTypes.Type(value = VideoComponent.class, name = "video"),
        @JsonSubTypes.Type(value = AtComponent.class, name = "at"),
        @JsonSubTypes.Type(value = RPSComponent.class, name = "rps"),
        @JsonSubTypes.Type(value = DiceComponent.class, name = "dice"),
        @JsonSubTypes.Type(value = ShakeComponent.class, name = "shake"),
        @JsonSubTypes.Type(value = PokeComponent.class, name = "poke"),
        @JsonSubTypes.Type(value = AnonymousComponent.class, name = "anonymous"),
        @JsonSubTypes.Type(value = ShareComponent.class, name = "share"),
        @JsonSubTypes.Type(value = ContactComponent.class, name = "contact"),
        @JsonSubTypes.Type(value = LocationComponent.class, name = "location"),
        @JsonSubTypes.Type(value = MusicComponent.class, name = "music"),
        @JsonSubTypes.Type(value = ForwardComponent.class, name = "forward"),
        @JsonSubTypes.Type(value = ForwardNodeComponent.class, name = "node"),
        @JsonSubTypes.Type(value = XMLMessageComponent.class, name = "xml"),
        @JsonSubTypes.Type(value = JsonMessageComponent.class, name = "json"),
})
public sealed interface MessageComponent permits
        AnonymousComponent, AtComponent, ContactComponent, DiceComponent, FaceEmojiComponent, ForwardComponent,
        ForwardNodeComponent, ImageComponent, JsonMessageComponent, LocationComponent, MusicComponent, PokeComponent,
        RPSComponent, RecordComponent, Reply, ShakeComponent, ShareComponent, TextComponent,
        VideoComponent, XMLMessageComponent {
}
