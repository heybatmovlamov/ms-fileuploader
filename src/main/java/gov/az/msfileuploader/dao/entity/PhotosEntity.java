package gov.az.msfileuploader.dao.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "photos_entity")
@Data
public class PhotosEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id ;
    private Integer userId ;
    private Integer photoPath ;
}
