package naughtyvoices.naughty.utilities;

import java.io.IOException;
import java.nio.file.*;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

@Component
public class TeacherDocumentStorage {

    @Value("${app.upload.directory}")
    private String uploadDirectory;


    public String save(MultipartFile file) throws IOException {

        Path directory = Paths.get(uploadDirectory)
                .toAbsolutePath()
                .normalize();

        Files.createDirectories(directory);

        String extension = getExtension(file.getOriginalFilename());

        String filename = UUID.randomUUID() + extension;

        Path destination = directory.resolve(filename).normalize();

        if (!destination.startsWith(directory)) {
            throw new IOException("Invalid file path");
        }

        Files.copy(
            file.getInputStream(),
            destination,
            StandardCopyOption.REPLACE_EXISTING
        );

        return filename;
    }


    private String getExtension(String originalFilename) {

        if (originalFilename == null ||
            !originalFilename.contains(".")) {
            throw new IllegalArgumentException("Invalid filename");
        }

        String extension = originalFilename.substring(
            originalFilename.lastIndexOf(".")
        ).toLowerCase();

        if (!extension.matches("\\.(pdf|doc|docx)")) {
            throw new IllegalArgumentException(
                "Only PDF, DOC and DOCX files are allowed"
            );
        }

        return extension;
    }

}

