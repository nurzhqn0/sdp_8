package models;

import interfaces.Document;
import interfaces.DocumentVisitor;

public class PDFDocument implements Document {
    private final String fileName;
    private final String content;
    private final int pageCount;

    public PDFDocument(String fileName, String content, int pageCount) {
        this.fileName = fileName;
        this.content = content;
        this.pageCount = pageCount;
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

    public int getPageCount() {
        return pageCount;
    }
}
