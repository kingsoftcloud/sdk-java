package ksyun.client.aicp.describenotebooks.v20240612;

import com.fasterxml.jackson.annotation.JsonProperty;
import common.BaseResponseModel;
import lombok.Data;
import lombok.ToString;

import java.util.List;

/**
* @Classname DescribeNotebooksResponse
* @Description DescribeNotebooks 返回体
*/
@Data
@ToString
public class DescribeNotebooksResponse extends BaseResponseModel {

    /**93fb4fcf-5adc-4284-b7c1-a355b971c3af*/
    @JsonProperty("RequestId")
    private String RequestId;

    /**开发任务信息列表*/
    @JsonProperty("Notebooks")
    private List<NotebooksDto> Notebooks;

    @Data
    @ToString
    public static class NotebooksDto {
        /**开发任务ID*/
        @JsonProperty("NotebookId")
        private String NotebookId;

        /**开发任务名称*/
        @JsonProperty("NotebookName")
        private String NotebookName;

        /**描述*/
        @JsonProperty("Description")
        private String Description;

        /***/
        @JsonProperty("Status")
        private NotebooksStatusDto Status;

        @Data
        @ToString
        public static class NotebooksStatusDto {
            /**状态*/
            @JsonProperty("State")
            private String State;

            /**提交时间*/
            @JsonProperty("SubmitTime")
            private String SubmitTime;

            /**开始时间*/
            @JsonProperty("StartTime")
            private String StartTime;

            /**结束时间*/
            @JsonProperty("EndTime")
            private String EndTime;

            /**信息*/
            @JsonProperty("Message")
            private String Message;

            /**本次运行时长（h:小时 m:分钟 s:秒）*/
            @JsonProperty("ExecutionTime")
            private String ExecutionTime;

        }

        /**自动保存镜像。当值为true时，开发任务停止前会执行自动保存镜像*/
        @JsonProperty("AutoSave")
        private Boolean AutoSave;

        /**镜像保存状态*/
        @JsonProperty("ImageSaveStatus")
        private String ImageSaveStatus;

        /**镜像ID*/
        @JsonProperty("ImageId")
        private String ImageId;

        /**GPU类型*/
        @JsonProperty("GPUType")
        private String GPUType;

        /**GPU卡数*/
        @JsonProperty("GPUNumber")
        private String GPUNumber;

        /**创建人ID*/
        @JsonProperty("CreateUser")
        private String CreateUser;

        /**命名空间*/
        @JsonProperty("Namespace")
        private String Namespace;

        /**资源组ID*/
        @JsonProperty("ResourcePoolId")
        private String ResourcePoolId;

        /**队列名称*/
        @JsonProperty("QueueName")
        private String QueueName;

        /**可见范围: 
• Creator ：个人私有 
• QueueMember ：队列内共享
*/
        @JsonProperty("AccessType")
        private String AccessType;

        /**创建时间*/
        @JsonProperty("CreateTime")
        private String CreateTime;

        /**修改时间*/
        @JsonProperty("UpdateTime")
        private String UpdateTime;

        /**弹性IP id*/
        @JsonProperty("AllocationId")
        private String AllocationId;

        /**开启SSH访问*/
        @JsonProperty("EnableSSH")
        private Boolean EnableSSH;

        /**SSH开启公网访问*/
        @JsonProperty("EnablePublicNetworkSSH")
        private Boolean EnablePublicNetworkSSH;

        /**SSH端口*/
        @JsonProperty("SSHPort")
        private Integer SSHPort;

        /**SSH公钥*/
        @JsonProperty("SSHAuthorizedKeys")
        private String SSHAuthorizedKeys;

        /**SSH私网IP*/
        @JsonProperty("PodIp")
        private String PodIp;

        /**SSH公网IP*/
        @JsonProperty("ExternalIp")
        private String ExternalIp;

        /**CPU核数*/
        @JsonProperty("CPUNum")
        private Integer CPUNum;

        /**内存Gi
*/
        @JsonProperty("Memory")
        private Integer Memory;

        /**镜像URL*/
        @JsonProperty("ImageUrl")
        private String ImageUrl;

        /**镜像来源
- 官方镜像 Official
- 自定义镜像 Personal 
- 第三方镜像ThirdParty*/
        @JsonProperty("ImageSource")
        private String ImageSource;

        /**第三方镜像配置ID*/
        @JsonProperty("ImageRegistryId")
        private String ImageRegistryId;

        /**第三方镜像仓库ID*/
        @JsonProperty("ImageRepoId")
        private String ImageRepoId;

        /**第三方镜像版本ID*/
        @JsonProperty("ImageTagId")
        private String ImageTagId;

        /**第三方镜像配置名称*/
        @JsonProperty("ImageRegistryName")
        private String ImageRegistryName;

        /**第三方镜像仓库名称*/
        @JsonProperty("ImageRepoName")
        private String ImageRepoName;

        /**第三方镜像版本名称*/
        @JsonProperty("ImageTagName")
        private String ImageTagName;

        /**存储配置信息*/
        @JsonProperty("StorageConfigs")
        private List<NotebooksStorageConfigsDto> StorageConfigs;

        @Data
        @ToString
        public static class NotebooksStorageConfigsDto {
            /**存储配置ID*/
            @JsonProperty("StorageConfigId")
            private String StorageConfigId;

            /**挂载路径*/
            @JsonProperty("MountPath")
            private String MountPath;

            /**挂载类型： • Code （代码） • DataSet（数据集） • Output（输出）*/
            @JsonProperty("StorageConfigType")
            private String StorageConfigType;

            /**挂载协议*/
            @JsonProperty("MountProtocol")
            private String MountProtocol;

        }

        /**自定义服务配置*/
        @JsonProperty("ServiceConfigs")
        private List<NotebooksServiceConfigsDto> ServiceConfigs;

        @Data
        @ToString
        public static class NotebooksServiceConfigsDto {
            /**服务名称*/
            @JsonProperty("Service")
            private String Service;

            /**端口*/
            @JsonProperty("Port")
            private Integer Port;

            /**开启公网访问*/
            @JsonProperty("EnablePublicNetwork")
            private Boolean EnablePublicNetwork;

        }

        /**标签*/
        @JsonProperty("Label")
        private NotebooksLabelDto Label;

        @Data
        @ToString
        public static class NotebooksLabelDto {
            /**自动清理策略ID*/
            @JsonProperty("TerminatePolicyId")
            private String TerminatePolicyId;

        }

        /**预估镜像大小，单位Gi*/
        @JsonProperty("EstimatedImageSize")
        private Double EstimatedImageSize;

        /**计算状态
- computing 计算中
- computed 计算完成*/
        @JsonProperty("ComputeStatus")
        private String ComputeStatus;

        /**仅调度到CPU节点。当GPUNumber为空或值为0时，此值有效*/
        @JsonProperty("RunOnCPU")
        private Boolean RunOnCPU;

        /**所在节点IP*/
        @JsonProperty("NodeIp")
        private String NodeIp;

        /**自动保存镜像配置*/
        @JsonProperty("AutoSaveConfig")
        private NotebooksAutoSaveConfigDto AutoSaveConfig;

        @Data
        @ToString
        public static class NotebooksAutoSaveConfigDto {
            /**ImageType 实例类型：
• Personal 个人版
• Official 企业版*/
            @JsonProperty("ImageType")
            private String ImageType;

            /**企业版实例ID*/
            @JsonProperty("OfficialInstance")
            private String OfficialInstance;

            /**企业版用户名*/
            @JsonProperty("UserName")
            private String UserName;

            /**命名空间*/
            @JsonProperty("Namespace")
            private String Namespace;

            /**镜像名称*/
            @JsonProperty("ImageRepo")
            private String ImageRepo;

        }

        /**是否挂载云盘*/
        @JsonProperty("EnableVolume")
        private Boolean EnableVolume;

        /**云盘配置，当EnableVolume=true时返回*/
        @JsonProperty("VolumeConfig")
        private NotebooksVolumeConfigDto VolumeConfig;

        @Data
        @ToString
        public static class NotebooksVolumeConfigDto {
            /**云盘类型*/
            @JsonProperty("VolumeType")
            private String VolumeType;

            /**云盘大小*/
            @JsonProperty("VolumeSize")
            private Integer VolumeSize;

            /**云盘ID*/
            @JsonProperty("VolumeId")
            private String VolumeId;

            /**云盘可用区*/
            @JsonProperty("AvailabilityZone")
            private String AvailabilityZone;

        }

        /**环境变量列表*/
        @JsonProperty("Envs")
        private List<NotebooksEnvsDto> Envs;

        @Data
        @ToString
        public static class NotebooksEnvsDto {
            /**环境变量Name*/
            @JsonProperty("Name")
            private String Name;

            /**环境变量Value*/
            @JsonProperty("Value")
            private String Value;

        }

        /**任务是否已删除*/
        @JsonProperty("Deleted")
        private Boolean Deleted;

        /**任务删除时间*/
        @JsonProperty("DeleteTime")
        private String DeleteTime;

        /**容器版本，有效值：
 - v1 (1.0版本)
 - v2 (2.0版本)*/
        @JsonProperty("KceVersion")
        private String KceVersion;

    }

    /**总数据条数*/
    @JsonProperty("TotalCount")
    private Integer TotalCount;

    /**页码*/
    @JsonProperty("Page")
    private Integer Page;

    /**单次调用可返回的最大条目数量*/
    @JsonProperty("PageSize")
    private Integer PageSize;

}
