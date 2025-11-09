package models;

import interfaces.Document;
import interfaces.DocumentVisitor;

public class DOCXDocument implements Document {
    private final String fileName;
    private final String content;
    private final int wordCount;

    public DOCXDocument(String fileName, String content, int wordCount) {
        this.fileName = fileName;
        this.content = content;
        this.wordCount = wordCount;
    }

    @Override
    public void accept(DocumentVisitor visitor) {
        visitor.visit(this);
    }

    @Override
    public String getFileName() {
        return fileName;
    }

    @Override
    public String getContent() {
        return content;
    }

    public int getWordCount() {
        return wordCount;
    }
}
