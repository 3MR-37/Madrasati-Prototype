import java.io.File;

public class ExamService {
    private Server primary = new Server("Primary"); // Primary server
    private Server backup = new Server("Backup");   // Backup server
    private final long MAX_FILE_SIZE = 100 * 1024 * 1024; // 100 MB

    // Upload student exam file with validation and redundancy
    public void uploadExamFile(File file) throws Exception {
        validateFile(file);      // Input validation (Fault Avoidance)
        saveWithRedundancy(file); // Save data with redundancy (Fault Tolerance)
    }

    // Validate file before processing
    private void validateFile(File file) throws Exception {
        if (file == null) throw new IllegalArgumentException("File cannot be null.");
        if (file.length() > MAX_FILE_SIZE) throw new IllegalArgumentException("File too large.");
    }

    // Save file to primary and backup servers
    private void saveWithRedundancy(File file) {
        boolean primarySuccess = false;
        boolean backupSuccess = false;

        try { primary.save(file); primarySuccess = true; } 
        catch (Exception e) { System.out.println(e.getMessage()); }

        try { backup.save(file); backupSuccess = true; } 
        catch (Exception e) { System.out.println(e.getMessage()); }

        if (!primarySuccess && !backupSuccess) {
            System.out.println("Critical Failure: Both servers failed!");
        } else {
            System.out.println("Exam file saved successfully with redundancy.");
        }
    }
}