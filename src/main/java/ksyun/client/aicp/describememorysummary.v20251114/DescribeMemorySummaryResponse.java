package ksyun.client.aicp.describememorysummary.v20251114;

import com.fasterxml.jackson.annotation.JsonProperty;
import common.BaseResponseModel;
import lombok.Data;
import lombok.ToString;

import java.util.List;

/**
* @Classname DescribeMemorySummaryResponse
* @Description DescribeMemorySummary 返回体
*/
@Data
@ToString
public class DescribeMemorySummaryResponse extends BaseResponseModel {

    /**请求追踪 ID*/
    @JsonProperty("RequestId")
    private String RequestId;

    /**最近一次摘要生成时间（毫秒时间戳），可空*/
    @JsonProperty("LastSummaryGeneratedAt")
    private Integer LastSummaryGeneratedAt;

    /**最近一次生成任务 ID，可空*/
    @JsonProperty("LatestTaskId")
    private String LatestTaskId;

    /**摘要列表*/
    @JsonProperty("Items")
    private List<ItemsDto> Items;

    @Data
    @ToString
    public static class ItemsDto {
        /**Definition 唯一标识*/
        @JsonProperty("DefinitionKey")
        private String DefinitionKey;

        /**Definition 中文名称*/
        @JsonProperty("DefinitionName")
        private String DefinitionName;

        /**模块类型*/
        @JsonProperty("Kind")
        private String Kind;

        /**聚合摘要正文*/
        @JsonProperty("SummaryText")
        private String SummaryText;

        /**生成摘要时的源制品数量*/
        @JsonProperty("SourceArtifactCount")
        private Integer SourceArtifactCount;

        /**源数据快照时间（毫秒时间戳）*/
        @JsonProperty("SourceSnapshotAt")
        private Integer SourceSnapshotAt;

        /**摘要生成时间（毫秒时间戳）*/
        @JsonProperty("GeneratedAt")
        private Integer GeneratedAt;

    }

}
