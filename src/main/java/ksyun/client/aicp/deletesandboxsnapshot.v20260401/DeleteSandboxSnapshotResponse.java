package ksyun.client.aicp.deletesandboxsnapshot.v20260401;

import com.fasterxml.jackson.annotation.JsonProperty;
import common.BaseResponseModel;
import lombok.Data;
import lombok.ToString;

import java.util.List;

/**
* @Classname DeleteSandboxSnapshotResponse
* @Description DeleteSandboxSnapshot 返回体
*/
@Data
@ToString
public class DeleteSandboxSnapshotResponse extends BaseResponseModel {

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

    }

}
