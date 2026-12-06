package naughtyvoices.naughty.models;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Types;
import java.util.UUID;

import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.stereotype.Component;
import naughtyvoices.naughty.utilities.SqlConnection;


@Component
public class DocumentsModel {
    public Integer id;
    public Integer user_id;
    public String document_name;
    public String original_filename;
    public String stored_filename;
    public String file_path;
    public String verification_status;
    public String review_notes;
    public String upload_date;
    public String reviewed_at;
    

    // Constructor empty
    public DocumentsModel() {
    }


    // Constructor get the id
    public DocumentsModel(Integer id) {
        this.id = id;
    }


    // Constructor get all data 
    public DocumentsModel(Integer user_id, String document_name, 
        String original_filename, String stored_filename, String file_path, String verification_status, 
        String review_notes, String upload_date, String reviewed_at) {
            
        this.user_id = user_id;
        this.document_name = document_name;
        this.original_filename = original_filename;
        this.stored_filename = stored_filename;
        this.file_path = file_path;
        this.verification_status = verification_status;
        this.upload_date = upload_date;
    }

    private static final long MAX_FILE_SIZE = 5 * 1024 * 1024;


    private boolean isValidExtension(String filename) {
        String lower = filename.toLowerCase();

        return lower.endsWith(".doc") || lower.endsWith(".docx") || lower.endsWith(".pdf");
    }


    public String loadDocument(
            Integer user_id,
            String documentName,
            MultipartFile file,
            String uploadDirectory) {

        if (user_id == null || user_id <= 0) {
            return "Invalid user";
        }

        if (file == null || file.isEmpty()) {
            return "Please select a document";
        }

        if (file.getSize() > MAX_FILE_SIZE) {
            return "The maximum file size is 5 MB";
        }

        original_filename = StringUtils.getFilename(
            file.getOriginalFilename()
        );

        if (!isValidExtension(original_filename)) {
            return "Invalid file extension";
        }

        String extension = original_filename.substring(
            original_filename.lastIndexOf(".")
        ).toLowerCase();

        // Universally Unique Identifier (UUID)
        stored_filename = UUID.randomUUID().toString() + extension;

        verification_status = "PENDING";

        Path destination = Paths.get(uploadDirectory)
            .resolve(user_id.toString())
            .resolve(stored_filename);

        boolean fileSaved = false;

        try {

            // Create the user's directory
            Files.createDirectories(destination.getParent());

            // Save the physical file
            Files.copy(file.getInputStream(), destination);
            fileSaved = true;

            // For develop file_path = "app.upload.directory=${user.home}/Downloads/naughty-uploads/teachers";
            file_path = destination.toAbsolutePath().toString();
            
            String sql = "{call register_teacher_document(?,?,?,?,?,?,?,?)}";

            try (
                Connection conn = SqlConnection.getConnection();
                CallableStatement insert = conn.prepareCall(sql)
            ) {
                insert.setInt(1, user_id);
                insert.setString(2, documentName);
                insert.setString(3, original_filename);
                insert.setString(4, stored_filename);
                insert.setString(5, file_path);

                String mimeType = file.getContentType();
                if (mimeType == null) {
                    mimeType = "application/octet-stream";
                }

                insert.setString(6, mimeType);
                insert.setLong(7, file.getSize());
                insert.registerOutParameter(8, Types.SMALLINT);
                insert.execute();

                int result = insert.getInt(8);

                if (result == 1) {
                    return "Document uploaded successfully";
                }

                Files.deleteIfExists(destination);
                return "Document registration failed";

            }

        } catch (IOException | SQLException e) {
            e.printStackTrace();

            // Remove the physical file if database registration failed
            if (fileSaved) {
                try {
                    Files.deleteIfExists(destination);
                } catch (IOException cleanupError) {
                    cleanupError.printStackTrace();
                }
            }
            return "Error uploading document: " + e.getMessage();
        }
    }


    
}

