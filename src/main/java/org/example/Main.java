package org.example;

import java.io.IOException;

public class Main {
    public static void main(String[] args) {
        if (args.length < 1 || args.length > 2) {
            printUsage();
            return;
        }

        String filePath = args[0];
        boolean saveToFile = args.length == 2 && args[1].equals("-o");

        try {
            FileStats stats = TextFileAnalyzer.analyzeFile(filePath);

            if (saveToFile) {
                TextFileAnalyzer.saveStatsToFile(stats, "stats.txt");
                System.out.println("Statistics saved to stats.txt");
            } else {
                System.out.println(stats.toString());
            }
        } catch (IOException e) {
            System.err.println("Error working with file: " + e.getMessage());
        }
    }

    private static void printUsage() {
        System.out.println("Usage:");
        System.out.println("  Console output: java -jar prak11.jar <file_path>");
        System.out.println("  Save to file: java -jar prak11.jar <file_path> -o");
        System.out.println("Examples:");
        System.out.println("  java -jar prak11.jar input.txt");
        System.out.println("  java -jar prak11.jar input.txt -o");
    }
}