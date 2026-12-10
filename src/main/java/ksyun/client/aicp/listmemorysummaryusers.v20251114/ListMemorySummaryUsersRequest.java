package ksyun.client.aicp.listmemorysummaryusers.v20251114;

import common.annotation.KsYunField;
import lombok.Builder;
import lombok.Data;
import lombok.ToString;

import java.util.List;
import java.util.Arrays;

/**
* @Classname ListMemorySummaryUsersRequest
* @Description 请求参数
*/
@Data
public class ListMemorySummaryUsersRequest{
    /**记忆库 ID*/
    @KsYunField(name="MemoryCollectionId")
    private String MemoryCollectionId;

    /**用户 ID */
    @KsYunField(name="UserIdKeyword")
    private String UserIdKeyword;

    /**排序字段：artifact_count | updated_at*/
    @KsYunField(name="SortBy")
    private String SortBy;

    /**排序方向：asc | desc*/
    @KsYunField(name="SortOrder")
    private String SortOrder;

    /**页码*/
    @KsYunField(name="Page")
    private Integer Page;

    /**每页数量*/
    @KsYunField(name="PageSize")
    private Integer PageSize;

}
