package org.example;

import java.io.IOException;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

public class Main {
    public static void main(String[] args) {
        try {
            // Принудительная установка кодировки
            System.setOut(new PrintStream(System.out, true, "UTF-8"));
            System.setErr(new PrintStream(System.err, true, "UTF-8"));
        } catch (Exception e) {
            e.printStackTrace();
        }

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
                System.out.println("Статистика сохранена в файл stats.txt");
            } else {
                // Вывод по частям
                System.out.println("Статистика файла:");
                System.out.println("Количество строк: " + stats.getLineCount());
                System.out.println("Количество слов: " + stats.getWordCount());
                System.out.println("Количество символов: " + stats.getCharCount());
            }
        } catch (IOException e) {
            System.err.println("Ошибка при работе с файлом: " + e.getMessage());
        }
    }

    private static void printUsage() {
        System.out.println("Использование:");
        System.out.println("  Вывод в консоль: java -jar prak11.jar <путь_к_файлу>");
        System.out.println("  Сохранение в файл: java -jar prak11.jar <путь_к_файлу> -o");
        System.out.println("Пример:");
        System.out.println("  java -jar prak11.jar input.txt");
        System.out.println("  java -jar prak11.jar input.txt -o");
    }
}