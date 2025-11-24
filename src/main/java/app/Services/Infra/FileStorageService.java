package app.Services.Infra;

import app.Config.FileStorageConfig;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.UUID;

@Service
public class FileStorageService {

    private Path fileStorageLocation;

    public FileStorageService(FileStorageConfig fileStorageLocation) {
        this.fileStorageLocation = Paths
                .get(fileStorageLocation.getUploadDir())
                .toAbsolutePath()
                .normalize();
    }

    public String uploadFile(MultipartFile file) {
        String fileName = StringUtils.cleanPath(file.getOriginalFilename());

        String extension = fileName.substring(fileName.lastIndexOf("."));
        String uuid = UUID.randomUUID().toString();
        String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        String name = uuid + timeStamp + extension;

        try {
            Path targetLocation = fileStorageLocation.resolve(name);

            file.transferTo(targetLocation);

            return name;

        } catch (IOException e){
            return e.getMessage();
        }
    }

}
