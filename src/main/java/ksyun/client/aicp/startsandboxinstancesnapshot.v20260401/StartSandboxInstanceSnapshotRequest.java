package ksyun.client.aicp.startsandboxinstancesnapshot.v20260401;

import common.annotation.KsYunField;
import lombok.Builder;
import lombok.Data;
import lombok.ToString;

import java.util.List;
import java.util.Arrays;

/**
* @Classname StartSandboxInstanceSnapshotRequest
* @Description 请求参数
*/
@Data
public class StartSandboxInstanceSnapshotRequest{
    /**快照 ID*/
    @KsYunField(name="SnapshotId")
    private String SnapshotId;

    /**存活时间（秒），默认 3600，范围 60-86400*/
    @KsYunField(name="Timeout")
    private Integer Timeout;

    /***/
    @KsYunField(name="Envs",type=2)
    private List<EnvsDto> EnvsList;

    @Data
    @ToString
    public static class EnvsDto {
        /***/
        @KsYunField(name="Key")
        private String Key;

        /***/
        @KsYunField(name="Value")
        private String Value;

    }

}
