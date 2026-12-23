package com.example.loganalyzer;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

public class LogStats {

    private int totalLines;
    private final Map<String, Integer> levelCounts = new LinkedHashMap<>();
    private final Map<String, Integer> errorMessages = new LinkedHashMap<>();

    public void incrementTotalLines() {
        totalLines++;
    }

    public void incrementLevelCount(String level) {
        Objects.requireNonNull(level, "level must not be null");
        levelCounts.merge(level, 1, Integer::sum);
    }

    public void recordErrorMessage(String message) {
        Objects.requireNonNull(message, "message must not be null");
        errorMessages.merge(message, 1, Integer::sum);
    }

    public int getTotalLines() {
        return totalLines;
    }

    public Map<String, Integer> getLevelCounts() {
        return Collections.unmodifiableMap(levelCounts);
    }

    public Map<String, Integer> getErrorMessages() {
        return Collections.unmodifiableMap(errorMessages);
    }
}