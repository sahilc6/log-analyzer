package com.example.loganalyzer;

import java.io.IOException;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.Map;

public class Main {

    private static final int DEFAULT_TOP_ERRORS = 3;

    public static void main(String[] args) {
        CliOptions options = parseArgs(args);
        if (options == null) {
            printUsage();
            System.exit(1);
            return;
        }

        LogAnalyzer analyzer = new LogAnalyzer();

        try {
            LogStats stats = analyzer.analyze(options.logFile());
            printReport(stats, options.topErrors());
        } catch (IOException e) {
            System.err.println("Failed to read log file: " + e.getMessage());
            System.exit(1);
        }
    }

    private static CliOptions parseArgs(String[] args) {
        if (args.length == 1) {
            return new CliOptions(Path.of(args[0]), DEFAULT_TOP_ERRORS);
        }

        if (args.length == 3 && "--top".equals(args[1])) {
            try {
                int topErrors = Integer.parseInt(args[2]);
                if (topErrors < 0) {
                    return null;
                }
                return new CliOptions(Path.of(args[0]), topErrors);
            } catch (NumberFormatException e) {
                return null;
            }
        }

        return null;
    }

    private static void printReport(LogStats stats, int topErrors) {
        System.out.println("Total lines: " + stats.getTotalLines());

        stats.getLevelCounts().forEach((level, count) -> System.out.println(level + ": " + count));

        System.out.println();
        System.out.println("Top errors:");

        stats.getErrorMessages().entrySet().stream()
                .sorted(
                        Map.Entry.<String, Integer>comparingByValue(Comparator.reverseOrder())
                                .thenComparing(Map.Entry.comparingByKey()))
                .limit(topErrors)
                .forEach(entry -> System.out.println(entry.getValue() + "x " + entry.getKey()));
    }

    private static void printUsage() {
        System.err.println("Usage:");
        System.err.println("  java -jar log-analyzer-cli.jar <log-file>");
        System.err.println("  java -jar log-analyzer-cli.jar <log-file> --top N");
    }

    private record CliOptions(Path logFile, int topErrors) {
    }
}