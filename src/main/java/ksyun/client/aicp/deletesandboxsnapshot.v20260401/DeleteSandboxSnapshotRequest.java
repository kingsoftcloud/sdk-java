package ksyun.client.aicp.deletesandboxsnapshot.v20260401;

import common.annotation.KsYunField;
import lombok.Builder;
import lombok.Data;
import lombok.ToString;

import java.util.List;
import java.util.Arrays;

/**
* @Classname DeleteSandboxSnapshotRequest
* @Description 请求参数
*/
@Data
public class DeleteSandboxSnapshotRequest{
    /***/
    @KsYunField(name="SnapshotId")
    private String SnapshotId;

}
