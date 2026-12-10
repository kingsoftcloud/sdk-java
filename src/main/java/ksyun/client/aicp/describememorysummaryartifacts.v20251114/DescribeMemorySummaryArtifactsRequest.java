package ksyun.client.aicp.describememorysummaryartifacts.v20251114;

import common.annotation.KsYunField;
import lombok.Builder;
import lombok.Data;
import lombok.ToString;

import java.util.List;
import java.util.Arrays;

/**
* @Classname DescribeMemorySummaryArtifactsRequest
* @Description 请求参数
*/
@Data
public class DescribeMemorySummaryArtifactsRequest{
    /**记忆库 ID*/
    @KsYunField(name="MemoryCollectionId")
    private String MemoryCollectionId;

    /**用户 ID*/
    @KsYunField(name="MemoryUserId")
    private String MemoryUserId;

    /**模块类型*/
    @KsYunField(name="Kind")
    private String Kind;

    /**Definition 精确匹配*/
    @KsYunField(name="DefinitionKey")
    private String DefinitionKey;

    /**页码*/
    @KsYunField(name="Page")
    private Integer Page;

    /**每页数量*/
    @KsYunField(name="PageSize")
    private Integer PageSize;

}
