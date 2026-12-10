package ksyun.client.aicp.describememorysummaryartifactfields.v20251114;

import common.annotation.KsYunField;
import lombok.Builder;
import lombok.Data;
import lombok.ToString;

import java.util.List;
import java.util.Arrays;

/**
* @Classname DescribeMemorySummaryArtifactFieldsRequest
* @Description 请求参数
*/
@Data
public class DescribeMemorySummaryArtifactFieldsRequest{
    /**记忆库 ID*/
    @KsYunField(name="MemoryCollectionId")
    private String MemoryCollectionId;

    /**模块类型*/
    @KsYunField(name="Kind")
    private String Kind;

    /**Definition 唯一标识*/
    @KsYunField(name="DefinitionKey")
    private String DefinitionKey;

}
