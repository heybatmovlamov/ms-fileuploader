package gov.az.msfileuploader.model.view;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PhotosView {

    private Integer id ;
    private Integer userId ;
    private Integer photoPath ;
}
