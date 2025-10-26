package org.example;

import java.io.IOException;

public class Main {
    public static void main(String[] args) {
        if (args.length != 1) {
            System.out.println("Использование: java -jar prak11.jar <путь_к_файлу>");
            System.out.println("Пример: java -jar prak11.jar input.txt");
            return;
        }

        String filePath = args[0];

        try {
            FileStats stats = TextFileAnalyzer.analyzeFile(filePath);
            System.out.println(stats.toString());
        } catch (IOException e) {
            System.err.println("Ошибка при чтении файла: " + e.getMessage());
        }
    }
}