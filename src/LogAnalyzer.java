package serialization.exercises;

import java.io.*;

public class LogAnalyzer {
    private final String filePath;
    private int errorCount;
    private int warningCount;
    private int infoCount;

    public LogAnalyzer(String filePath) {
        this.filePath = filePath;
        reset();
    }

    public void count() {
        File file = new File(filePath);

        if (!file.exists()) {
            System.out.println("❌ Log file does not exist: " + filePath);
            return;
        }

        reset();

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String upperLine = line.toUpperCase();

                if (upperLine.contains("ERROR")) errorCount++;
                if (upperLine.contains("WARNING")) warningCount++;
                // Ignore INFO lines starting with "INFO LOG ANALYSIS EXECUTED AT"
                if (upperLine.contains("INFO") && !upperLine.startsWith("INFO LOG ANALYSIS EXECUTED AT"))
                    infoCount++;
            }
        } catch (IOException e) {
            System.out.println("⚠️ Error reading file: " + e.getMessage());
        }
    }

    public void printCounts() {
        System.out.println("📊 Log Analysis Results:");
        System.out.println("Errors:   " + errorCount);
        System.out.println("Warnings: " + warningCount);
        System.out.println("Info:     " + infoCount);
    }

    // Getters for summary
    public int getErrorCount() { return errorCount; }
    public int getWarningCount() { return warningCount; }
    public int getInfoCount() { return infoCount; }

    private void reset() {
        this.errorCount = 0;
        this.warningCount = 0;
        this.infoCount = 0;
    }
}
