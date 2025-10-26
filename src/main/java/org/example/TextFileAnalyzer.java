package org.example;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;


public class TextFileAnalyzer {


    public static FileStats analyzeFile(String filePath) throws IOException {
        int lineCount = 0;
        int wordCount = 0;
        long charCount = 0;

        // Способ 1: Точный подсчет всех символов файла
        String content = new String(Files.readAllBytes(Paths.get(filePath)), StandardCharsets.UTF_8);
        charCount = content.length();

        // Подсчет строк и слов
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                // Пропускаем полностью пустые строки
                if (line.trim().isEmpty()) {
                    continue;
                }

                lineCount++;
                wordCount += countWords(line);
            }
        }

        return new FileStats(lineCount, wordCount, (int)charCount);
    }

    public static FileStats analyzeFileDetailed(String filePath) throws IOException {
        int lineCount = 0;
        int wordCount = 0;
        int charCountWithoutNewlines = 0;
        int totalCharCount = 0;

        byte[] fileBytes = Files.readAllBytes(Paths.get(filePath));
        totalCharCount = fileBytes.length;

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue;
                }

                lineCount++;
                wordCount += countWords(line);
                charCountWithoutNewlines += line.length();
            }
        }

        System.out.println("Детальная статистика:");
        System.out.println("- Символов всего (байт): " + totalCharCount);
        System.out.println("- Символов без новых строк: " + charCountWithoutNewlines);
        System.out.println("- Символов новых строк: " + (totalCharCount - charCountWithoutNewlines));

        return new FileStats(lineCount, wordCount, totalCharCount);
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