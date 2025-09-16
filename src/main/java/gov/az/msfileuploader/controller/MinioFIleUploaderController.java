package gov.az.msfileuploader.controller;

import gov.az.msfileuploader.model.view.MinioView;
import gov.az.msfileuploader.service.MinioService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/uploader")
public class MinioFIleUploaderController {

    private final MinioService service;

    //todo bu gedib birdefekik file yukleyir isteye gore qovluqda yaratmaq olur
    @PostMapping
    public ResponseEntity<MinioView> uploadFile(@RequestParam("file") MultipartFile file,
                                                @RequestParam String userId ,
                                                @RequestParam(required = false) String path)  {
        return ResponseEntity.ok(service.uploadFile(file, userId , path));
    }

    //todo fileni yukleyir
    @GetMapping
    public ResponseEntity<String> downloadFile(@RequestParam("fileName") String fileName) {
        return ResponseEntity.ok(service.getFileUrl(fileName));
    }


    //todo Murad userId tokenden getireceksen icinden gotureceksen atacaqsan muveqqeti bele yazmisam
    @PostMapping("/path")
    public ResponseEntity<MinioView> uploadPath(@RequestParam String userId ,
                                                @RequestParam String path)  {
        return ResponseEntity.ok(service.uploadPath(userId , path));
    }
}
