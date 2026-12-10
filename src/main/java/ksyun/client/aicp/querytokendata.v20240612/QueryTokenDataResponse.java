package ksyun.client.aicp.querytokendata.v20240612;

import com.fasterxml.jackson.annotation.JsonProperty;
import common.BaseResponseModel;
import lombok.Data;
import lombok.ToString;

import java.util.List;

/**
* @Classname QueryTokenDataResponse
* @Description QueryTokenData 返回体
*/
@Data
@ToString
public class QueryTokenDataResponse extends BaseResponseModel {

    /**总条数，分页展示用。*/
    @JsonProperty("TotalCount")
    private Long TotalCount;

    /**本次获取数据的最后一条值，分页游标。*/
    @JsonProperty("LastKey")
    private String LastKey;

    /**总的输入tokens量*/
    @JsonProperty("SumInputToken")
    private Long SumInputToken;

    /**总的输出tokens量*/
    @JsonProperty("SumOutputToken")
    private Long SumOutputToken;

    /**总的tokens量*/
    @JsonProperty("SumTotalToken")
    private Long SumTotalToken;

    /***/
    @JsonProperty("Data")
    private List<DataDto> Data;

    @Data
    @ToString
    public static class DataDto {
        /**按模型分组统计的模型名*/
        @JsonProperty("Model")
        private String Model;

        /**输入tokens量*/
        @JsonProperty("InputToken")
        private Long InputToken;

        /**输出tokens量*/
        @JsonProperty("OutputToken")
        private Long OutputToken;

        /**输入和输出tokens量*/
        @JsonProperty("TotalToken")
        private Long TotalToken;

        /**缓存命中量*/
        @JsonProperty("TotalCacheToken")
        private Long TotalCacheToken;

        /**缓存未命中量*/
        @JsonProperty("TotalCacheMissToken")
        private Long TotalCacheMissToken;

        /**联网搜索次数*/
        @JsonProperty("TotalWebSearch")
        private Long TotalWebSearch;

        /**生成图片数量（张）*/
        @JsonProperty("TotalImageCount")
        private Long TotalImageCount;

        /**生成视频时长（s）*/
        @JsonProperty("TotalVideoDuration")
        private Long TotalVideoDuration;

        /**网页解析次数*/
        @JsonProperty("TotalWebParser")
        private Long TotalWebParser;

        /**分组后的分组值。例如model时为deepseek-r1-0528，keyId时为API-KEY-1165271279093415936，endpointId时为ep-m-20260411073552-fsnp9 .*/
        @JsonProperty("GroupByValue")
        private String GroupByValue;

        /**输入图片张数*/
        @JsonProperty("TotalInputImageCount")
        private Long TotalInputImageCount;

        /**视频时长，单位秒*/
        @JsonProperty("TotalVideoDuration")
        private Double TotalVideoDuration;

        /**音频缓存token量*/
        @JsonProperty("TotalCacheAudioToken")
        private Long TotalCacheAudioToken;

        /**图片缓存token量*/
        @JsonProperty("TotalCacheImageToken")
        private Long TotalCacheImageToken;

        /**显式缓存量（qwen系列模型专有）*/
        @JsonProperty("TotalEphemeralCacheToken")
        private Long TotalEphemeralCacheToken;

        /**音频缓存未命中token量*/
        @JsonProperty("TotalCacheMissAudioToken")
        private Long TotalCacheMissAudioToken;

        /**图片缓存未命中token量*/
        @JsonProperty("TotalCacheMissImageToken")
        private Long TotalCacheMissImageToken;

        /**文本转语音文字数*/
        @JsonProperty("TotalVoiceWordCount")
        private Long TotalVoiceWordCount;

        /**图片输出token量*/
        @JsonProperty("TotalImageOutputToken")
        private Long TotalImageOutputToken;

        /**文本输出token量*/
        @JsonProperty("TotalTextOutputToken")
        private Long TotalTextOutputToken;

        /**5分钟缓存写入量*/
        @JsonProperty("TotalCreationCache5mToken")
        private Long TotalCreationCache5mToken;

        /**1小时缓存写入量*/
        @JsonProperty("TotalCreationCache1hToken")
        private Long TotalCreationCache1hToken;

        /**30分钟缓存写入量*/
        @JsonProperty("TotalCreationCache30mToken")
        private Long TotalCreationCache30mToken;

        /**12小时缓存写入量*/
        @JsonProperty("TotalCreationCache12hToken")
        private Long TotalCreationCache12hToken;

    }

    /**总的缓存命中量*/
    @JsonProperty("SumTotalCacheToken")
    private Long SumTotalCacheToken;

    /**总的缓存未命中量*/
    @JsonProperty("SumTotalCacheMissToken")
    private Long SumTotalCacheMissToken;

    /**总的联网搜索次数*/
    @JsonProperty("SumTotalWebSearch")
    private Long SumTotalWebSearch;

    /**总共生成图片数量（张）*/
    @JsonProperty("SumTotalImageCount")
    private Long SumTotalImageCount;

    /**总共生成视频时长（s）*/
    @JsonProperty("SumTotalVideoDuration")
    private Long SumTotalVideoDuration;

    /**网页解析次数*/
    @JsonProperty("SumTotalWebParser")
    private Long SumTotalWebParser;

    /**总的音频缓存量*/
    @JsonProperty("SumTotalCacheAudioToken")
    private Long SumTotalCacheAudioToken;

    /**总的图片缓存token量*/
    @JsonProperty("SumTotalCacheImageToken")
    private Long SumTotalCacheImageToken;

    /**总的显式缓存命中量*/
    @JsonProperty("SumTotalEphemeralCacheToken")
    private Long SumTotalEphemeralCacheToken;

    /**总的音频未命中量*/
    @JsonProperty("SumTotalCacheMissAudioToken")
    private Long SumTotalCacheMissAudioToken;

    /**总队图片缓存未命中量*/
    @JsonProperty("SumTotalCacheMissImageToken")
    private Long SumTotalCacheMissImageToken;

    /**总的文转语音文字输入字符数*/
    @JsonProperty("SumTotalVoiceWordCount")
    private Long SumTotalVoiceWordCount;

    /**总的图片输出token数*/
    @JsonProperty("SumTotalImageOutputToken")
    private Long SumTotalImageOutputToken;

    /**总的5分钟缓存写入量*/
    @JsonProperty("SumTotalCreationCache5mToken")
    private Long SumTotalCreationCache5mToken;

    /**总的1小时缓存写入量*/
    @JsonProperty("SumTotalCreationCache1hToken")
    private Long SumTotalCreationCache1hToken;

    /**总的30分支缓存写入*/
    @JsonProperty("SumTotalCreationCache30mToken")
    private Long SumTotalCreationCache30mToken;

    /**总的12小时缓存写入*/
    @JsonProperty("SumTotalCreationCache12hToken")
    private Long SumTotalCreationCache12hToken;

}
