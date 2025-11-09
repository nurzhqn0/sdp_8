package visitors;

import interfaces.DocumentVisitor;
import models.*;
import java.util.*;

public class DocumentValidator implements DocumentVisitor {
    private final List<String> validationResults = new ArrayList<>();

    @Override
    public void visit(PDFDocument pdf) {
        boolean isValid = pdf.getPageCount() > 0 && !pdf.getContent().isEmpty();
        String result = String.format("PDF %s: %s",
                pdf.getFileName(), isValid ? "VALID" : "INVALID");
        validationResults.add(result);
        System.out.println(result);
    }

    @Override
    public void visit(DOCXDocument docx) {
        boolean isValid = docx.getWordCount() > 0 && !docx.getContent().isEmpty();
        String result = String.format("DOCX %s: %s",
                docx.getFileName(), isValid ? "VALID" : "INVALID");
        validationResults.add(result);
        System.out.println(result);
    }

    @Override
    public void visit(TXTDocument txt) {
        boolean isValid = txt.getLineCount() > 0 && !txt.getContent().isEmpty();
        String result = String.format("TXT %s: %s",
                txt.getFileName(), isValid ? "VALID" : "INVALID");
        validationResults.add(result);
        System.out.println(result);
    }

    public List<String> getValidationResults() {
        return new ArrayList<>(validationResults);
    }
}
