package ksyun.client.aicp.batchmodifyqueueuserquota.v20240612;

import com.fasterxml.jackson.annotation.JsonProperty;
import common.BaseResponseModel;
import lombok.Data;
import lombok.ToString;

import java.util.List;

/**
* @Classname BatchModifyQueueUserQuotaResponse
* @Description BatchModifyQueueUserQuota 返回体
*/
@Data
@ToString
public class BatchModifyQueueUserQuotaResponse extends BaseResponseModel {

    /**请求Id*/
    @JsonProperty("RequestId")
    private String RequestId;

    /**队列Id*/
    @JsonProperty("QueueId")
    private String QueueId;

}
