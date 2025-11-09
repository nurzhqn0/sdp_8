package visitors;

import interfaces.DocumentVisitor;
import models.*;
import java.util.*;

public class WatermarkApplier implements DocumentVisitor {
    private final String watermarkText;
    private final List<String> watermarkedFiles = new ArrayList<>();

    public WatermarkApplier(String watermarkText) {
        this.watermarkText = watermarkText;
    }

    @Override
    public void visit(PDFDocument pdf) {
        String watermark = String.format("[WATERMARK: %s] Applied to PDF: %s",
                watermarkText, pdf.getFileName());
        watermarkedFiles.add(pdf.getFileName());
        System.out.println(watermark);
    }

    @Override
    public void visit(DOCXDocument docx) {
        String watermark = String.format("[WATERMARK: %s] Applied to DOCX: %s",
                watermarkText, docx.getFileName());
        watermarkedFiles.add(docx.getFileName());
        System.out.println(watermark);
    }

    @Override
    public void visit(TXTDocument txt) {
        String watermark = String.format("[WATERMARK: %s] Applied to TXT: %s",
                watermarkText, txt.getFileName());
        watermarkedFiles.add(txt.getFileName());
        System.out.println(watermark);
    }

    public List<String> getWatermarkedFiles() {
        return new ArrayList<>(watermarkedFiles);
    }
}
