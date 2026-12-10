package ksyun.client.aicp.batchmodifyqueueuserquota.v20240612;

import common.annotation.KsYunField;
import lombok.Builder;
import lombok.Data;
import lombok.ToString;

import java.util.List;
import java.util.Arrays;

/**
* @Classname BatchModifyQueueUserQuotaRequest
* @Description 请求参数
*/
@Data
public class BatchModifyQueueUserQuotaRequest{
    /**队列Id*/
    @KsYunField(name="QueueId")
    private String QueueId;

    /**配置项列表*/
    @KsYunField(name="QuotaItems",type=2)
    private List<QuotaItemsDto> QuotaItemsList;

    @Data
    @ToString
    public static class QuotaItemsDto {
        /**子账号Id*/
        @KsYunField(name="SubAccountId")
        private String SubAccountId;

        /**数据类型，有效值：
- percent，百分比
- absolute，绝对值*/
        @KsYunField(name="LimitMode")
        private String LimitMode;

        /**百分比，取值0~100*/
        @KsYunField(name="PercentLimit")
        private Integer PercentLimit;

        /**绝对值，不可超过队列配额*/
        @KsYunField(name="AbsoluteLimit")
        private QuotaItemsAbsoluteLimitDto AbsoluteLimit;

        @Data
        @ToString
        public static class QuotaItemsAbsoluteLimitDto {
            /**CPU上限*/
            @KsYunField(name="CPUNum")
            private Integer CPUNum;

            /**GPU上限*/
            @KsYunField(name="GPUNum")
            private Integer GPUNum;

            /**内存上限*/
            @KsYunField(name="MemoryNum")
            private Integer MemoryNum;

            /**云盘上限*/
            @KsYunField(name="VolumeNum")
            private Integer VolumeNum;

        }

    }

}
