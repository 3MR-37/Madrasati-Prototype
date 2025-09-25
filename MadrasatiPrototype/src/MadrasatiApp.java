import java.io.File;

public class MadrasatiApp {
    public static void main(String[] args) {
        // Initialize core services
        ExamService examService = new ExamService();
        NotificationService notificationService = new NotificationService();
        
        // Simulate multiple students uploading exams concurrently
        for (int i = 1; i <= 5; i++) {
            int studentId = i;
            new Thread(() -> {
                File examFile = new File("student_" + studentId + "_exam.pdf");
                try {
                    examService.uploadExamFile(examFile); // Upload file with validation and protection
                    notificationService.sendNotification(
                        "Student " + studentId + " submitted exam."); // Send notification
                } catch (Exception e) {
                    System.out.println("Error for student " + studentId + ": " + e.getMessage());
                }
            }).start();
        }
    }
}