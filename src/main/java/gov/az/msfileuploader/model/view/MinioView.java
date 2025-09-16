package gov.az.msfileuploader.model.view;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class MinioView {

    private String fileName;
    private boolean success;
    private String message;
}
