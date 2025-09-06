package io.ib67.ob4j.event;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import io.ib67.ob4j.event.notice.friend.FriendAddNotice;
import io.ib67.ob4j.event.notice.friend.FriendMessageRecallNotice;
import io.ib67.ob4j.event.notice.group.*;
import io.ib67.ob4j.event.request.friend.FriendAddRequest;
import io.ib67.ob4j.event.request.group.GroupJoinRequest;
import lombok.Getter;

@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.PROPERTY,
        property = "notice_type"
)
@JsonSubTypes({
        @JsonSubTypes.Type(value = FriendAddNotice.class, name = "friend_add"),
        @JsonSubTypes.Type(value = FriendMessageRecallNotice.class, name = "friend_recall"),
        @JsonSubTypes.Type(value = GroupAdminChangeNotice.class, name = "group_admin"),
        @JsonSubTypes.Type(value = GroupFileUploadNotice.class, name = "group_upload"),
        @JsonSubTypes.Type(value = GroupMemberJoinNotice.class, name = "group_increase"),
        @JsonSubTypes.Type(value = GroupMemberQuitNotice.class, name = "group_decrease"),
        @JsonSubTypes.Type(value = GroupMessageRecallNotice.class, name = "group_recall"),
        @JsonSubTypes.Type(value = GroupMuteNotice.class, name = "group_ban"),
        @JsonSubTypes.Type(value = GroupNotifyNotice.class, name = "notify"),
})
@Getter
public class NoticeEvent extends OneBotEvent {
    protected final String noticeType;
    public NoticeEvent(long time, long selfId, String noticeType) {
        super(time, selfId, "notice");
        this.noticeType = noticeType;
    }
}
