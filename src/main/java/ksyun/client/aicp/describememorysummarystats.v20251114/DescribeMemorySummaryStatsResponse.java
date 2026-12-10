package ksyun.client.aicp.describememorysummarystats.v20251114;

import com.fasterxml.jackson.annotation.JsonProperty;
import common.BaseResponseModel;
import lombok.Data;
import lombok.ToString;

import java.util.List;

/**
* @Classname DescribeMemorySummaryStatsResponse
* @Description DescribeMemorySummaryStats 返回体
*/
@Data
@ToString
public class DescribeMemorySummaryStatsResponse extends BaseResponseModel {

    /**请求追踪 ID*/
    @JsonProperty("RequestId")
    private String RequestId;

    /**用户 ID*/
    @JsonProperty("UserId")
    private String UserId;

    /**制品总数*/
    @JsonProperty("ArtifactCount")
    private Integer ArtifactCount;

    /**最近制品更新时间（毫秒时间戳）*/
    @JsonProperty("LastArtifactUpdatedAt")
    private Integer LastArtifactUpdatedAt;

    /**四类模块统计：profile | insight | foresight | skill*/
    @JsonProperty("Kinds")
    private List<KindsDto> Kinds;

    @Data
    @ToString
    public static class KindsDto {
        /**模块类型*/
        @JsonProperty("Kind")
        private String Kind;

        /**该模块制品数量*/
        @JsonProperty("ArtifactCount")
        private Integer ArtifactCount;

        /**该模块 Definition 统计列表*/
        @JsonProperty("Definitions")
        private List<KindsDefinitionsDto> Definitions;

        @Data
        @ToString
        public static class KindsDefinitionsDto {
            /**Definition 唯一标识*/
            @JsonProperty("DefinitionKey")
            private String DefinitionKey;

            /**Definition 中文名称*/
            @JsonProperty("DefinitionName")
            private String DefinitionName;

            /**该 Definition 下制品数量*/
            @JsonProperty("ArtifactCount")
            private Integer ArtifactCount;

        }

    }

}
