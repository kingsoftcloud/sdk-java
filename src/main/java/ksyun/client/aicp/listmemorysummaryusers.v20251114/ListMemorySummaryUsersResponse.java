package ksyun.client.aicp.listmemorysummaryusers.v20251114;

import com.fasterxml.jackson.annotation.JsonProperty;
import common.BaseResponseModel;
import lombok.Data;
import lombok.ToString;

import java.util.List;

/**
* @Classname ListMemorySummaryUsersResponse
* @Description ListMemorySummaryUsers 返回体
*/
@Data
@ToString
public class ListMemorySummaryUsersResponse extends BaseResponseModel {

    /**请求追踪 ID*/
    @JsonProperty("RequestId")
    private String RequestId;

    /**用户总数*/
    @JsonProperty("Total")
    private Integer Total;

    /**用户列表*/
    @JsonProperty("Items")
    private List<ItemsDto> Items;

    @Data
    @ToString
    public static class ItemsDto {
        /**用户 ID*/
        @JsonProperty("UserId")
        private String UserId;

        /**该用户记忆制品总数*/
        @JsonProperty("ArtifactCount")
        private Integer ArtifactCount;

        /**最近制品更新时间（毫秒时间戳）*/
        @JsonProperty("LastArtifactUpdatedAt")
        private Integer LastArtifactUpdatedAt;

    }

}
