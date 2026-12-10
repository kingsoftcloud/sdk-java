package ksyun.client.aicp.resumesandboxinstance.v20260401;

import common.annotation.KsYunField;
import lombok.Builder;
import lombok.Data;
import lombok.ToString;

import java.util.List;
import java.util.Arrays;

/**
* @Classname ResumeSandboxInstanceRequest
* @Description 请求参数
*/
@Data
public class ResumeSandboxInstanceRequest{
    /***/
    @KsYunField(name="InstanceId")
    private String InstanceId;

    /***/
    @KsYunField(name="Timeout")
    private Integer Timeout;

}
