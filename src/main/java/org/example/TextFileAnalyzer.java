package org.example;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

/**
 * Утилита для анализа текстовых файлов
 */
public class TextFileAnalyzer {

    /**
     * Анализирует файл и возвращает статистику
     */
    public static FileStats analyzeFile(String filePath) throws IOException {
        int lineCount = 0;
        int wordCount = 0;
        int charCount = 0;

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                lineCount++;
                charCount += line.length() + 1; // +1 для символа новой строки
                wordCount += countWords(line);
            }
        }

        return new FileStats(lineCount, wordCount, charCount);
    }

    /**
     * Подсчитывает слова в строке
     */
    private static int countWords(String line) {
        if (line == null || line.trim().isEmpty()) {
            return 0;
        }

        String[] words = line.trim().split("\\s+");
        return words.length;
    }

    /**
     * Сохраняет статистику в файл
     */
    public static void saveStatsToFile(FileStats stats, String outputPath) throws IOException {
        try (PrintWriter writer = new PrintWriter(new FileWriter(outputPath))) {
            writer.println(stats.toString());
        }
    }
}