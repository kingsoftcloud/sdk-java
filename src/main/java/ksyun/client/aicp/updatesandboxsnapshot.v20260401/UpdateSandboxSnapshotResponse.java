package ksyun.client.aicp.updatesandboxsnapshot.v20260401;

import com.fasterxml.jackson.annotation.JsonProperty;
import common.BaseResponseModel;
import lombok.Data;
import lombok.ToString;

import java.util.List;

/**
* @Classname UpdateSandboxSnapshotResponse
* @Description UpdateSandboxSnapshot 返回体
*/
@Data
@ToString
public class UpdateSandboxSnapshotResponse extends BaseResponseModel {

    /***/
    @JsonProperty("RequestId")
    private String RequestId;

    /***/
    @JsonProperty("Data")
    private DataDto Data;

    @Data
    @ToString
    public static class DataDto {
        /***/
        @JsonProperty("SnapshotId")
        private String SnapshotId;

        /***/
        @JsonProperty("SnapshotName")
        private String SnapshotName;

        /***/
        @JsonProperty("InstanceId")
        private String InstanceId;

        /***/
        @JsonProperty("TemplateId")
        private String TemplateId;

        /***/
        @JsonProperty("Status")
        private String Status;

        /***/
        @JsonProperty("InstanceQuota")
        private Integer InstanceQuota;

        /***/
        @JsonProperty("SandboxCount")
        private Integer SandboxCount;

        /***/
        @JsonProperty("CreatedAt")
        private String CreatedAt;

        /***/
        @JsonProperty("RuntimeBackend")
        private String RuntimeBackend;

    }

}
