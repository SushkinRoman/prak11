package org.example;

import java.nio.charset.StandardCharsets;


public class FileStats {
    private int lineCount;
    private int wordCount;
    private int charCount;

    public FileStats(int lineCount, int wordCount, int charCount) {
        this.lineCount = lineCount;
        this.wordCount = wordCount;
        this.charCount = charCount;
    }


    public int getLineCount() { return lineCount; }
    public int getWordCount() { return wordCount; }
    public int getCharCount() { return charCount; }

    @Override
    public String toString() {

        String result = String.format("Статистика файла:%n" +
                        "Количество строк: %d%n" +
                        "Количество слов: %d%n" +
                        "Количество символов: %d",
                lineCount, wordCount, charCount);
        return new String(result.getBytes(StandardCharsets.UTF_8), StandardCharsets.UTF_8);
    }
}