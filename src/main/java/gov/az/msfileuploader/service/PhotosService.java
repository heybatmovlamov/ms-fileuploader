package gov.az.msfileuploader.service;

import gov.az.msfileuploader.dao.repository.PhotosRepository;
import gov.az.msfileuploader.mapper.PhotoMapper;
import gov.az.msfileuploader.model.request.PhotosRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PhotosService {

    private final PhotosRepository repository;
    private final PhotoMapper mapper;

    //todo fikirlesdim ki istifadeciye gore db ye gedib save edirdim pathi  yoxlamaq lazimdir
    public  void uploadPhotoPath(final String userId, final String path) {
        final PhotosRequest request = PhotosRequest.builder().userId(userId).photoPath(path).build();
        repository.save(mapper.toEntity(request));
    }

}
