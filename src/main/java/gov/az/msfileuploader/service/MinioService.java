package gov.az.msfileuploader.service;

import gov.az.msfileuploader.model.view.MinioView;
import io.minio.GetPresignedObjectUrlArgs;
import io.minio.MinioClient;
import io.minio.PutObjectArgs;
import io.minio.http.Method;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.ByteArrayInputStream;

@Slf4j
@Service
@RequiredArgsConstructor
public class MinioService {

    private final MinioClient minioClient;
    private final PhotosService photosService;

    @Value("${minio.bucket}")
    private String bucketName;

    public MinioView uploadFile(final MultipartFile file, final String userId, final String path) {
        if (file.isEmpty()) {
            throw new RuntimeException("Upload failed : file not supported");
        }
        try {
            byte[] fileBytes = file.getBytes();

            String objectName = userId + "/" + path + "/" + file.getOriginalFilename();
            minioClient.putObject(PutObjectArgs.builder()
                    .bucket(bucketName)
                    .object(objectName)
                    .stream(new ByteArrayInputStream(fileBytes), fileBytes.length, -1)
                    .contentType(file.getContentType())
                    .build());

            log.info("File [{}] uploaded for user [{}]", file.getOriginalFilename(), userId);

            photosService.uploadPhotoPath(userId, path);

            return MinioView.builder()
                    .fileName(file.getOriginalFilename())
                    .success(true)
                    .message("Successfully uploaded file [" + file.getOriginalFilename() + "]")
                    .build();
        } catch (Exception e) {
            throw new RuntimeException("File upload failed: " + e.getMessage(), e);
        }
    }

    //todo exception handling
    public String getFileUrl(final String fileName) {
        try {
            return minioClient.getPresignedObjectUrl(
                    GetPresignedObjectUrlArgs.builder()
                            .method(Method.GET)
                            .bucket("bucket")
                            .object(fileName)
                            .expiry(60 * 60)
                            .build()
            );
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }


    public MinioView uploadPath(final String userId, final String path) {
        String objectName = userId + "/" + path + "/";

        try (ByteArrayInputStream emptyStream = new ByteArrayInputStream(new byte[]{})) {
            minioClient.putObject(
                    PutObjectArgs.builder()
                            .bucket(bucketName)
                            .object(objectName)
                            .stream(emptyStream, 0, -1)
                            .contentType("application/x-directory")
                            .build()
            );

            return MinioView.builder()
                    .fileName(path)
                    .success(true)
                    .message("Successfully created path [" + objectName + "]")
                    .build();

        } catch (Exception e) {
            throw new RuntimeException("Failed to create path [" + path + "]", e);
        }
    }

}