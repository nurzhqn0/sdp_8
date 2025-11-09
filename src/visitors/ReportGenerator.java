package visitors;

import interfaces.DocumentVisitor;
import models.*;
import java.util.*;

public class ReportGenerator implements DocumentVisitor {
    private final List<String> reports = new ArrayList<>();

    @Override
    public void visit(PDFDocument pdf) {
        String report = String.format("PDF Report: %s | Pages: %d | Size: %d chars",
                pdf.getFileName(), pdf.getPageCount(), pdf.getContent().length());
        reports.add(report);
        System.out.println(report);
    }

    @Override
    public void visit(DOCXDocument docx) {
        String report = String.format("DOCX Report: %s | Words: %d | Size: %d chars",
                docx.getFileName(), docx.getWordCount(), docx.getContent().length());
        reports.add(report);
        System.out.println(report);
    }

    @Override
    public void visit(TXTDocument txt) {
        String report = String.format("TXT Report: %s | Lines: %d | Size: %d chars",
                txt.getFileName(), txt.getLineCount(), txt.getContent().length());
        reports.add(report);
        System.out.println(report);
    }

    public List<String> getReports() {
        return new ArrayList<>(reports);
    }
}
