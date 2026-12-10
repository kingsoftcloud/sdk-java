package ksyun.client.aicp.describememorysummary.v20251114;

import common.annotation.KsYunField;
import lombok.Builder;
import lombok.Data;
import lombok.ToString;

import java.util.List;
import java.util.Arrays;

/**
* @Classname DescribeMemorySummaryRequest
* @Description 请求参数
*/
@Data
public class DescribeMemorySummaryRequest{
    /**记忆库 ID*/
    @KsYunField(name="MemoryCollectionId")
    private String MemoryCollectionId;

    /**用户 ID*/
    @KsYunField(name="MemoryUserId")
    private String MemoryUserId;

    /**模块过滤：`profile` \| `insight` \| `foresight` \| `skill`，不传返回全部*/
    @KsYunField(name="Kind")
    private String Kind;

    /**Definition 精确过滤*/
    @KsYunField(name="DefinitionKey")
    private String DefinitionKey;

}
