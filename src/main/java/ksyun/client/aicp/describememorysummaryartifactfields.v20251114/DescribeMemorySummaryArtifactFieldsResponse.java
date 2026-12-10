package ksyun.client.aicp.describememorysummaryartifactfields.v20251114;

import com.fasterxml.jackson.annotation.JsonProperty;
import common.BaseResponseModel;
import lombok.Data;
import lombok.ToString;

import java.util.List;

/**
* @Classname DescribeMemorySummaryArtifactFieldsResponse
* @Description DescribeMemorySummaryArtifactFields 返回体
*/
@Data
@ToString
public class DescribeMemorySummaryArtifactFieldsResponse extends BaseResponseModel {

    /**请求追踪 ID*/
    @JsonProperty("RequestId")
    private String RequestId;

    /**Definition 元数据列表*/
    @JsonProperty("Items")
    private List<ItemsDto> Items;

    @Data
    @ToString
    public static class ItemsDto {
        /**Definition 唯一标识*/
        @JsonProperty("DefinitionKey")
        private String DefinitionKey;

        /**模块类型*/
        @JsonProperty("Kind")
        private String Kind;

        /**Definition 中文名称*/
        @JsonProperty("Name")
        private String Name;

        /**Definition 描述*/
        @JsonProperty("Description")
        private String Description;

        /**字段元数据*/
        @JsonProperty("Fields")
        private ItemsFieldsDto Fields;

        @Data
        @ToString
        public static class ItemsFieldsDto {
            /**动态数据*/
            @JsonProperty("payload")
            private ItemsFieldsPayloadDto Payload;

            @Data
            @ToString
            public static class ItemsFieldsPayloadDto {
                /**字段中文名*/
                @JsonProperty("Name")
                private String Name;

                /**字段描述*/
                @JsonProperty("Description")
                private String Description;

                /**是否必填*/
                @JsonProperty("Required")
                private Boolean Required;

            }

        }

    }

}
