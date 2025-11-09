package models;

import interfaces.Document;
import interfaces.DocumentVisitor;

public class TXTDocument implements Document {
    private final String fileName;
    private final String content;
    private final int lineCount;

    public TXTDocument(String fileName, String content, int lineCount) {
        this.fileName = fileName;
        this.content = content;
        this.lineCount = lineCount;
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

    public int getLineCount() {
        return lineCount;
    }
}
