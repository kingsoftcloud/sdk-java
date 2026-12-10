package ksyun.client.aicp.pausesandboxinstance.v20260401;

import common.annotation.KsYunField;
import lombok.Builder;
import lombok.Data;
import lombok.ToString;

import java.util.List;
import java.util.Arrays;

/**
* @Classname PauseSandboxInstanceRequest
* @Description 请求参数
*/
@Data
public class PauseSandboxInstanceRequest{
    /***/
    @KsYunField(name="InstanceId")
    private String InstanceId;

}
