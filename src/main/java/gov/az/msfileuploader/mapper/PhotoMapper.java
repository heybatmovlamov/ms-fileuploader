package gov.az.msfileuploader.mapper;

import gov.az.msfileuploader.dao.entity.PhotosEntity;
import gov.az.msfileuploader.model.request.PhotosRequest;
import gov.az.msfileuploader.model.view.PhotosView;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.factory.Mappers;

import static org.mapstruct.InjectionStrategy.CONSTRUCTOR;
import static org.mapstruct.ReportingPolicy.IGNORE;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING,
        injectionStrategy = CONSTRUCTOR,
        unmappedSourcePolicy = IGNORE,
        unmappedTargetPolicy = IGNORE)
public interface PhotoMapper {

    PhotoMapper INSTANCE = Mappers.getMapper(PhotoMapper.class);


    PhotosView toView(PhotosEntity entity);

    PhotosEntity toEntity(PhotosRequest request);

//    @AfterMapping
//    default void setDefaults(@MappingTarget UserEntity entity) {
//        entity.setStatus(ACTIVE);
//        entity.setRole(USER);
//    }
}
