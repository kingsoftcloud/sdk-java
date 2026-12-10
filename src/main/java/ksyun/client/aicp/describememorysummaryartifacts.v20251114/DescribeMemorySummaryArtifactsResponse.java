package ksyun.client.aicp.describememorysummaryartifacts.v20251114;

import com.fasterxml.jackson.annotation.JsonProperty;
import common.BaseResponseModel;
import lombok.Data;
import lombok.ToString;

import java.util.List;

/**
* @Classname DescribeMemorySummaryArtifactsResponse
* @Description DescribeMemorySummaryArtifacts 返回体
*/
@Data
@ToString
public class DescribeMemorySummaryArtifactsResponse extends BaseResponseModel {

    /**请求追踪 ID*/
    @JsonProperty("RequestId")
    private String RequestId;

    /**实例总数*/
    @JsonProperty("Total")
    private Integer Total;

    /**实例列表*/
    @JsonProperty("Items")
    private List<ItemsDto> Items;

    @Data
    @ToString
    public static class ItemsDto {
        /**实例 ID*/
        @JsonProperty("InstanceId")
        private String InstanceId;

        /**所属记忆库 ID*/
        @JsonProperty("Namespace")
        private String Namespace;

        /**用户 ID*/
        @JsonProperty("UserId")
        private String UserId;

        /**Definition 唯一标识*/
        @JsonProperty("DefinitionKey")
        private String DefinitionKey;

        /**模块类型*/
        @JsonProperty("Kind")
        private String Kind;

        /**标题*/
        @JsonProperty("Title")
        private String Title;

        /**实例内容*/
        @JsonProperty("Payload")
        private ItemsPayloadDto Payload;

        @Data
        @ToString
        public static class ItemsPayloadDto {
            /***/
            @JsonProperty("rule")
            private String Rule;

            /***/
            @JsonProperty("scope")
            private String Scope;

            /***/
            @JsonProperty("rationale")
            private String Rationale;

        }

        /**单条摘要文本*/
        @JsonProperty("SummaryText")
        private String SummaryText;

        /**标签*/
        @JsonProperty("Labels")
        private ItemsLabelsDto Labels;

        @Data
        @ToString
        public static class ItemsLabelsDto {
            /***/
            @JsonProperty("project")
            private String Project;

        }

        /**状态*/
        @JsonProperty("Status")
        private String Status;

        /**置信度 0-1*/
        @JsonProperty("Confidence")
        private Double Confidence;

        /**证据数量*/
        @JsonProperty("EvidenceCount")
        private Integer EvidenceCount;

        /**生效起始时间（毫秒时间戳）*/
        @JsonProperty("ValidFrom")
        private Integer ValidFrom;

        /**生效结束时间（毫秒时间戳）*/
        @JsonProperty("ValidTo")
        private Integer ValidTo;

        /**版本号*/
        @JsonProperty("VersionNo")
        private Integer VersionNo;

        /**创建时间*/
        @JsonProperty("CreatedAt")
        private Integer CreatedAt;

        /**最近更新时间*/
        @JsonProperty("UpdatedAt")
        private Integer UpdatedAt;

    }

}
