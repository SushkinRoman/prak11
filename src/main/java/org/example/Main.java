package org.example;

import java.io.IOException;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

public class Main {
    public static void main(String[] args) {
        System.setOut(new PrintStream(System.out, true, StandardCharsets.UTF_8));
        System.setErr(new PrintStream(System.err, true, StandardCharsets.UTF_8));
        if (args.length < 1 || args.length > 2) {
            printUsage();
            return;
        }

        String filePath = args[0];
        boolean detailed = args.length == 2 && args[1].equals("-d");
        boolean saveToFile = args.length == 2 && args[1].equals("-o");

        try {
            FileStats stats;
            if (detailed) {
                stats = TextFileAnalyzer.analyzeFileDetailed(filePath);
            } else {
                stats = TextFileAnalyzer.analyzeFile(filePath);
            }

            if (saveToFile) {
                TextFileAnalyzer.saveStatsToFile(stats, "stats.txt");
                System.out.println("Статистика сохранена в файл stats.txt");
            } else {
                System.out.println(stats.toString());
            }
        } catch (IOException e) {
            System.err.println("Ошибка при работе с файлом: " + e.getMessage());
        }
    }

    private static void printUsage() {
        System.out.println("Использование:");
        System.out.println("  Вывод в консоль: java -jar prak11.jar <путь_к_файлу>");
        System.out.println("  Детальная статистика: java -jar prak11.jar <путь_к_файлу> -d");
        System.out.println("  Сохранение в файл: java -jar prak11.jar <путь_к_файлу> -o");
        System.out.println("Пример:");
        System.out.println("  java -jar prak11.jar input.txt");
        System.out.println("  java -jar prak11.jar input.txt -d");
        System.out.println("  java -jar prak11.jar input.txt -o");
    }
}