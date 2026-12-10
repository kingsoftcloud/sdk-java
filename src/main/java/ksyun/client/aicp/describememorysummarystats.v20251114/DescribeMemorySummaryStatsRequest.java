package ksyun.client.aicp.describememorysummarystats.v20251114;

import common.annotation.KsYunField;
import lombok.Builder;
import lombok.Data;
import lombok.ToString;

import java.util.List;
import java.util.Arrays;

/**
* @Classname DescribeMemorySummaryStatsRequest
* @Description 请求参数
*/
@Data
public class DescribeMemorySummaryStatsRequest{
    /**记忆库 ID*/
    @KsYunField(name="MemoryCollectionId")
    private String MemoryCollectionId;

    /**用户 ID*/
    @KsYunField(name="MemoryUserId")
    private String MemoryUserId;

}
