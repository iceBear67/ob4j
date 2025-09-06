package io.ib67.ob4j.event.notice.group;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.ib67.ob4j.event.notice.GroupEvent;
import io.ib67.ob4j.event.NoticeEvent;
import lombok.Builder;
import lombok.Getter;

@Getter
public class GroupFileUploadNotice extends NoticeEvent implements GroupEvent {
    protected final long groupId;
    protected final long userId;
    protected final GroupFile file;

    @Builder
    protected GroupFileUploadNotice(long time, long selfId, long groupId, long userId, GroupFile file) {
        super(time, selfId, "group_upload");
        this.groupId = groupId;
        this.userId = userId;
        this.file = file;
    }

    public static record GroupFile(
            String id,
            String name,
            long size,
            @JsonProperty("busid")
            long busId
    ) {
    }
}
