package ksyun.client.aicp.resumesandboxinstance.v20260401;

import com.fasterxml.jackson.annotation.JsonProperty;
import common.BaseResponseModel;
import lombok.Data;
import lombok.ToString;

import java.util.List;

/**
* @Classname ResumeSandboxInstanceResponse
* @Description ResumeSandboxInstance 返回体
*/
@Data
@ToString
public class ResumeSandboxInstanceResponse extends BaseResponseModel {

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
        @JsonProperty("InstanceId")
        private String InstanceId;

        /***/
        @JsonProperty("Status")
        private String Status;

        /***/
        @JsonProperty("Timeout")
        private Integer Timeout;

        /***/
        @JsonProperty("RuntimeBackend")
        private String RuntimeBackend;

    }

}
