package serialization.exercises;

import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Main {
    public static void main(String[] args) {
        // Absolute paths
        String projectDir = System.getProperty("user.dir");
        String logFilePath = projectDir + File.separator + "src" + File.separator + "app.log";
        String summaryFilePath = projectDir + File.separator + "src" + File.separator + "log_summary.txt";

        System.out.println("📁 Using log file: " + logFilePath + "\n");

        // Reset log file to original content
        createOrResetLogFile(logFilePath);

        // Analyze log
        LogAnalyzer analyzer = new LogAnalyzer(logFilePath);
        analyzer.count();
        analyzer.printCounts();

        // Append summary
        writeSummaryToFile(summaryFilePath, analyzer);

        // Append timestamped INFO line AFTER analysis
        appendTimestampInfo(logFilePath);
    }

    private static void createOrResetLogFile(String filePath) {
        File file = new File(filePath);

        try {
            file.getParentFile().mkdirs();

            // Overwrite old log with original lines
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(file, false))) {
                writer.write("ERROR Database connection failed\n");
                writer.write("ERROR Null pointer exception\n");
                writer.write("WARNING Low memory\n");
                writer.write("INFO Application started\n");
                writer.write("INFO Request handled successfully\n");
            }

            System.out.println("📝 Log file created/reset with original entries.\n");

        } catch (IOException e) {
            System.err.println("❌ Error creating/resetting log file: " + e.getMessage());
        }
    }

    private static void writeSummaryToFile(String summaryPath, LogAnalyzer analyzer) {
        File summaryFile = new File(summaryPath);

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(summaryFile, true))) {
            if (summaryFile.length() == 0) {
                writer.write(String.format("%-20s | %-7s | %-9s | %-5s%n",
                        "Timestamp", "Errors", "Warnings", "Info"));
                writer.write("-----------------------------------------------\n");
            }

            String timestamp = LocalDateTime.now()
                    .format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));

            writer.write(String.format("%-20s | %-7d | %-9d | %-5d%n",
                    timestamp,
                    analyzer.getErrorCount(),
                    analyzer.getWarningCount(),
                    analyzer.getInfoCount()));

            System.out.println("\n🧾 Summary appended to: " + summaryPath);

        } catch (IOException e) {
            System.err.println("❌ Error writing summary: " + e.getMessage());
        }
    }

    // Append a timestamped INFO line AFTER analysis (does not affect counts)
    private static void appendTimestampInfo(String logFilePath) {
        File file = new File(logFilePath);

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file, true))) {
            String timestamp = LocalDateTime.now()
                    .format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
            writer.write("INFO Log analysis executed at " + timestamp + "\n");
            System.out.println("✅ Timestamped INFO line appended to log file.");
        } catch (IOException e) {
            System.err.println("❌ Error appending timestamp INFO: " + e.getMessage());
        }
    }
}
