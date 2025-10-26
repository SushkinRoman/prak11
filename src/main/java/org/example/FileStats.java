package org.example;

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
        return "File Statistics:\n" +
                "Line count: " + lineCount + "\n" +
                "Word count: " + wordCount + "\n" +
                "Character count: " + charCount;
    }

}