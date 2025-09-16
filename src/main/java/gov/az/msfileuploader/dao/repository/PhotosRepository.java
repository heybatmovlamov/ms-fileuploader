package gov.az.msfileuploader.dao.repository;

import gov.az.msfileuploader.dao.entity.PhotosEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PhotosRepository extends JpaRepository<PhotosEntity, Long> {


}
