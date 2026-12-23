package com.example.loganalyzer;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Objects;

public class LogAnalyzer {

    private static final List<String> LOG_LEVELS = List.of("ERROR", "WARN", "INFO");
    private static final String ERROR_LEVEL = "ERROR";

    public LogStats analyze(Path logFile) throws IOException {
        Objects.requireNonNull(logFile, "logFile must not be null");

        LogStats stats = new LogStats();

        try (BufferedReader reader = Files.newBufferedReader(logFile, StandardCharsets.UTF_8)) {
            String line;
            while ((line = reader.readLine()) != null) {
                processLine(line, stats);
            }
        }

        return stats;
    }

    private void processLine(String line, LogStats stats) {
        stats.incrementTotalLines();

        for (String level : LOG_LEVELS) {
            if (matchesLevel(line, level)) {
                stats.incrementLevelCount(level);

                if (ERROR_LEVEL.equals(level)) {
                    stats.recordErrorMessage(extractMessage(line, level));
                }
                return;
            }
        }
    }

    private boolean matchesLevel(String line, String level) {
        if (!line.startsWith(level)) {
            return false;
        }
        return line.length() == level.length() || Character.isWhitespace(line.charAt(level.length()));
    }

    private String extractMessage(String line, String level) {
        return line.length() <= level.length()
                ? ""
                : line.substring(level.length()).trim();
    }
}