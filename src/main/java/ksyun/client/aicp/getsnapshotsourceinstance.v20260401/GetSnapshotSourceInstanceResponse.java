package ksyun.client.aicp.getsnapshotsourceinstance.v20260401;

import com.fasterxml.jackson.annotation.JsonProperty;
import common.BaseResponseModel;
import lombok.Data;
import lombok.ToString;

import java.util.List;

/**
* @Classname GetSnapshotSourceInstanceResponse
* @Description GetSnapshotSourceInstance 返回体
*/
@Data
@ToString
public class GetSnapshotSourceInstanceResponse extends BaseResponseModel {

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
        @JsonProperty("TemplateId")
        private String TemplateId;

        /***/
        @JsonProperty("CreateTime")
        private String CreateTime;

        /***/
        @JsonProperty("TemplateConfig")
        private DataTemplateConfigDto TemplateConfig;

        @Data
        @ToString
        public static class DataTemplateConfigDto {
            /***/
            @JsonProperty("TemplateName")
            private String TemplateName;

            /***/
            @JsonProperty("TemplateType")
            private String TemplateType;

            /***/
            @JsonProperty("TemplateCategory")
            private String TemplateCategory;

            /***/
            @JsonProperty("RuntimeBackend")
            private String RuntimeBackend;

            /***/
            @JsonProperty("ImageSource")
            private String ImageSource;

            /***/
            @JsonProperty("ImageUrl")
            private String ImageUrl;

            /***/
            @JsonProperty("ImageTag")
            private String ImageTag;

            /***/
            @JsonProperty("ImageSize")
            private Double ImageSize;

            /***/
            @JsonProperty("ListenPorts")
            private List<Integer> ListenPorts;

            /***/
            @JsonProperty("NetworkConfig")
            private DataTemplateConfigNetworkConfigDto NetworkConfig;

            @Data
            @ToString
            public static class DataTemplateConfigNetworkConfigDto {
                /***/
                @JsonProperty("PublicNetworkEnable")
                private Boolean PublicNetworkEnable;

                /***/
                @JsonProperty("PrivateNetworkEnable")
                private Boolean PrivateNetworkEnable;

            }

        }

        /***/
        @JsonProperty("SandboxConfig")
        private DataSandboxConfigDto SandboxConfig;

        @Data
        @ToString
        public static class DataSandboxConfigDto {
            /***/
            @JsonProperty("Cpu")
            private Integer Cpu;

            /***/
            @JsonProperty("Memory")
            private Integer Memory;

            /***/
            @JsonProperty("DiskSize")
            private Integer DiskSize;

            /***/
            @JsonProperty("Envs")
            private List<DataSandboxConfigEnvsDto> Envs;

            @Data
            @ToString
            public static class DataSandboxConfigEnvsDto {
                /***/
                @JsonProperty("Key")
                private String Key;

                /***/
                @JsonProperty("Value")
                private String Value;

            }

            /***/
            @JsonProperty("Ks3MountConfig")
            private DataSandboxConfigKs3MountConfigDto Ks3MountConfig;

            @Data
            @ToString
            public static class DataSandboxConfigKs3MountConfigDto {
            }

            /***/
            @JsonProperty("KpfsMountConfig")
            private DataSandboxConfigKpfsMountConfigDto KpfsMountConfig;

            @Data
            @ToString
            public static class DataSandboxConfigKpfsMountConfigDto {
            }

        }

    }

}
