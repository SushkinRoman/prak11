package org.example;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;

public class TextFileAnalyzer {

    public static FileStats analyzeFile(String filePath) throws IOException {
        int lineCount = 0;
        int wordCount = 0;
        int charCount = 0;

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                // Пропускаем полностью пустые строки
                if (line.trim().isEmpty()) {
                    continue;
                }

                lineCount++;
                wordCount += countWords(line);

                // Считаем ТОЛЬКО видимые символы (убираем все управляющие символы)
                String cleanLine = line.replaceAll("[\\p{Cntrl}]", "");
                charCount += cleanLine.length();
            }
        }

        return new FileStats(lineCount, wordCount, charCount);
    }

    private static int countWords(String line) {
        if (line == null || line.trim().isEmpty()) {
            return 0;
        }

        String[] words = line.trim().split("\\s+");
        return words.length;
    }

    public static void saveStatsToFile(FileStats stats, String outputPath) throws IOException {
        try (PrintWriter writer = new PrintWriter(new OutputStreamWriter(
                new FileOutputStream(outputPath), StandardCharsets.UTF_8))) {
            writer.println(stats.toString());
        }
    }
}