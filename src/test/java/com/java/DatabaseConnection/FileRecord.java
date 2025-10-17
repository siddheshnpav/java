package com.java.DatabaseConnection;

import java.io.*;
import java.sql.*;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.Date;


public class FileRecord {
    private Date timestamp;
    private String filePath;
    private int fileSize;
    private String rmd5;
    private String flag;

    public FileRecord(Date timestamp, String filePath, int fileSize, String rmd5, String flag) {
        this.timestamp = timestamp;
        this.filePath = filePath;
        this.fileSize = fileSize;
        this.rmd5 = rmd5;
        this.flag = flag;
    }

    public static FileRecord parseLine(String line) throws Exception {
        String cleanLine = line.replaceAll("[^\\x00-\\x7F]", "").trim();
        String[] parts = cleanLine.split("\\s{2,}|\t");
        if (parts.length < 2) throw new IllegalArgumentException("Invalid line format");

        String dateStr = parts[0].trim();
        String[] fileParts = parts[1].split(",");
        if (fileParts.length < 4) throw new IllegalArgumentException("Invalid file data");

        SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy hh:mm:ss a", Locale.ENGLISH);
        Date timestamp = sdf.parse(dateStr);

        String filePath = fileParts[0];
        int fileSize = Integer.parseInt(fileParts[1]);
        String rmd5 = fileParts[2];
        String flag = fileParts[3];

        return new FileRecord(timestamp, filePath, fileSize, rmd5, flag);
    }

    public void insertIntoDatabase(Connection conn) throws SQLException {
        String sql = "INSERT INTO falsepos (timestamp, file_path, file_size, rmd5, flag) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setTimestamp(1, new java.sql.Timestamp(timestamp.getTime()));
            stmt.setString(2, filePath);
            stmt.setInt(3, fileSize);
            stmt.setString(4, rmd5);
            stmt.setString(5, flag);
            stmt.executeUpdate();
        }
    }

    public static void main(String[] args) throws IOException {
        String inputDir = "C:\\falsepos";
        String doneDir = inputDir + "\\done";
        String logDirPath = inputDir + "\\log";
        String logFilePath = logDirPath + "\\log.txt";
        String errorFilePath = logDirPath + "\\error.log";

        String jdbcUrl = "jdbc:mysql://localhost:3306/falsepos_db";
        String username = "root";
        String password = "root";

        File folder = new File(inputDir);
        File[] files = folder.listFiles((dir, name) -> name.toLowerCase().endsWith(".log"));

        if (files == null || files.length == 0) {
            System.out.println("📂 No .log files found in " + inputDir);
            return;
        }

        File logDir = new File(logDirPath);
        if (!logDir.exists()) logDir.mkdirs();

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            System.err.println("🚨 MySQL JDBC Driver not found.");
            return;
        }

        try (Connection conn = DriverManager.getConnection(jdbcUrl, username, password)) {
            if (conn != null && !conn.isClosed()) {
                System.out.println("✅ MySQL connection established successfully.");
                try (FileWriter fw = new FileWriter(logFilePath, true)) {
                    fw.write("✅ MySQL connection established successfully.\n");
                }
            } else {
                System.err.println("🚫 Failed to establish MySQL connection.");
                return;
            }

            for (File file : files) {
                System.out.println("📄 Processing: " + file.getName());
                int successCount = 0;
                int lineNum = 1;

                try (BufferedReader reader = new BufferedReader(new InputStreamReader(new FileInputStream(file), "UTF-16LE"))) {
                    String line;
                    while ((line = reader.readLine()) != null) {
                        System.out.println("🔍 Line " + lineNum + ": " + line);

                        try (FileWriter fw = new FileWriter(logFilePath, true)) {
                            fw.write("Line " + lineNum + ": " + line + "\n");
                        } catch (IOException logEx) {
                            System.err.println("⚠️ Failed to write to log.txt: " + logEx.getMessage());
                        }

                        try {
                            FileRecord record = parseLine(line);
                            record.insertIntoDatabase(conn);
                            successCount++;
                        } catch (Exception e) {
                            System.err.println("❌ Line " + lineNum + ": " + e.getMessage());

                            try (FileWriter fw = new FileWriter(errorFilePath, true)) {
                                fw.write("Line " + lineNum + ": " + line + " --> " + e.getMessage() + "\n");
                            } catch (IOException logEx) {
                                System.err.println("⚠️ Failed to write to error.log: " + logEx.getMessage());
                            }
                        }

                        lineNum++;
                    }
                }

                File doneFolder = new File(doneDir);
                if (!doneFolder.exists()) doneFolder.mkdirs();

                File destFile = new File(doneFolder, file.getName());
                if (file.renameTo(destFile)) {
                    System.out.println("✅ Moved to done: " + destFile.getAbsolutePath());
                } else {
                    System.err.println("⚠️ Failed to move file: " + file.getName());
                }

                System.out.println("📥 Inserted " + successCount + " records from " + file.getName());
            }

        } catch (SQLException e) {
            System.err.println("🚨 DB error: " + e.getMessage());
        }
    }
}
