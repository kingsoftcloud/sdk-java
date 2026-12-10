package ksyun.client.aicp.importkcbasedocuments.v20251114;

import com.fasterxml.jackson.annotation.JsonProperty;
import common.BaseResponseModel;
import lombok.Data;
import lombok.ToString;

import java.util.List;

/**
* @Classname ImportKcbaseDocumentsResponse
* @Description ImportKcbaseDocuments 返回体
*/
@Data
@ToString
public class ImportKcbaseDocumentsResponse extends BaseResponseModel {

    /***/
    @JsonProperty("RequestId")
    private String RequestId;

    /***/
    @JsonProperty("Documents")
    private List<DocumentsDto> Documents;

    @Data
    @ToString
    public static class DocumentsDto {
        /***/
        @JsonProperty("DocumentId")
        private String DocumentId;

        /***/
        @JsonProperty("Name")
        private String Name;

        /***/
        @JsonProperty("Source")
        private String Source;

        /***/
        @JsonProperty("DisplayStatus")
        private String DisplayStatus;

        /***/
        @JsonProperty("Error")
        private String Error;

    }

}
