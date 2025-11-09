package visitors;

import interfaces.DocumentVisitor;
import models.*;
import java.util.*;

public class MetadataAdder implements DocumentVisitor {
    private final Map<String, Map<String, String>> documentMetadata = new HashMap<>();

    @Override
    public void visit(PDFDocument pdf) {
        Map<String, String> metadata = new HashMap<>();
        metadata.put("type", "PDF");
        metadata.put("pages", String.valueOf(pdf.getPageCount()));
        metadata.put("fileName", pdf.getFileName());
        documentMetadata.put(pdf.getFileName(), metadata);
        System.out.println("Metadata added to PDF: " + pdf.getFileName());
    }

    @Override
    public void visit(DOCXDocument docx) {
        Map<String, String> metadata = new HashMap<>();
        metadata.put("type", "DOCX");
        metadata.put("words", String.valueOf(docx.getWordCount()));
        metadata.put("fileName", docx.getFileName());
        documentMetadata.put(docx.getFileName(), metadata);
        System.out.println("Metadata added to DOCX: " + docx.getFileName());
    }

    @Override
    public void visit(TXTDocument txt) {
        Map<String, String> metadata = new HashMap<>();
        metadata.put("type", "TXT");
        metadata.put("lines", String.valueOf(txt.getLineCount()));
        metadata.put("fileName", txt.getFileName());
        documentMetadata.put(txt.getFileName(), metadata);
        System.out.println("Metadata added to TXT: " + txt.getFileName());
    }

    public Map<String, Map<String, String>> getAllMetadata() {
        return new HashMap<>(documentMetadata);
    }
}
