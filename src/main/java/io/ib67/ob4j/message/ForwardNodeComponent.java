package io.ib67.ob4j.message;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import lombok.With;

import java.util.List;

/**
 * expect id, all are in/out.
 * id is conflict with other fields.
 * https://github.com/botuniverse/onebot-11/blob/master/message/segment.md#%E5%90%88%E5%B9%B6%E8%BD%AC%E5%8F%91%E8%87%AA%E5%AE%9A%E4%B9%89%E8%8A%82%E7%82%B9
 *
 * @param id       out only
 * @param userId
 * @param nickName
 * @param content
 */
@With
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public
record ForwardNodeComponent(
        String id,
        String userId,
        @JsonProperty("nickname")
        String nickName,
        List<MessageComponent> content
) implements MessageComponent {
}
