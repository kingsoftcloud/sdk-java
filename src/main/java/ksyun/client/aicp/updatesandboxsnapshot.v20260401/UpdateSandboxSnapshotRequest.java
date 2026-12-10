package ksyun.client.aicp.updatesandboxsnapshot.v20260401;

import common.annotation.KsYunField;
import lombok.Builder;
import lombok.Data;
import lombok.ToString;

import java.util.List;
import java.util.Arrays;

/**
* @Classname UpdateSandboxSnapshotRequest
* @Description 请求参数
*/
@Data
public class UpdateSandboxSnapshotRequest{
    /***/
    @KsYunField(name="SnapshotId")
    private String SnapshotId;

    /***/
    @KsYunField(name="InstanceQuota")
    private Integer InstanceQuota;

}
