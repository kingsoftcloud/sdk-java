package ksyun.client.aicp.importkcbasedocuments.v20251114;

import common.annotation.KsYunField;
import lombok.Builder;
import lombok.Data;
import lombok.ToString;

import java.util.List;
import java.util.Arrays;

/**
* @Classname ImportKcbaseDocumentsRequest
* @Description 请求参数
*/
@Data
public class ImportKcbaseDocumentsRequest{
    /***/
    @KsYunField(name="DatasetId")
    private String DatasetId;

    /***/
    @KsYunField(name="SourceType")
    private String SourceType;

    /***/
    @KsYunField(name="Ks3Paths",type=2)
    private List<String> Ks3PathsList;

    /***/
    @KsYunField(name="Ks3Files",type=2)
    private List<String> Ks3FilesList;

    /***/
    @KsYunField(name="WpsFiles",type=2)
    private List<String> WpsFilesList;

    /***/
    @KsYunField(name="WpsUrls",type=2)
    private List<String> WpsUrlsList;

    /***/
    @KsYunField(name="Publinks",type=2)
    private List<String> PublinksList;

    /***/
    @KsYunField(name="Ks3Credential")
    private Ks3CredentialDto Ks3Credential;

    @Data
    @ToString
    public static class Ks3CredentialDto {
        /**动态参数*/
        @KsYunField(name="Params")
        private String Params;

    }

    /***/
    @KsYunField(name="ParserId")
    private String ParserId;

    /***/
    @KsYunField(name="SecurityProcessingEnabled")
    private Boolean SecurityProcessingEnabled;

}
