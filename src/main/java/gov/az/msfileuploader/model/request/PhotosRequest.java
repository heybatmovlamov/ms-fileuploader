package gov.az.msfileuploader.model.request;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class PhotosRequest {

    private String userId;
    private String photoPath;
}
