import interfaces.Document;
import models.*;
import visitors.*;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Document Processing with Visitor Pattern ===\n");

        // create document
        List<Document> documents = new ArrayList<>();
        documents.add(new PDFDocument("contract.pdf", "Contract content here", 5));
        documents.add(new DOCXDocument("proposal.docx", "Proposal content", 1200));
        documents.add(new TXTDocument("notes.txt", "Meeting notes", 45));

        // visitors
        ReportGenerator reportGenerator = new ReportGenerator();
        MetadataAdder metadataAdder = new MetadataAdder();
        WatermarkApplier watermarkApplier = new WatermarkApplier("AITU");
        DocumentValidator validator = new DocumentValidator();

        // ReportGenerator
        System.out.println("--- Generating Reports ---");
        for (Document doc : documents) {
            doc.accept(reportGenerator);
        }

        // Metadata
        System.out.println("\n--- Adding Metadata ---");
        for (Document doc : documents) {
            doc.accept(metadataAdder);
        }

        // Watermark
        System.out.println("\n--- Applying Watermarks ---");
        for (Document doc : documents) {
            doc.accept(watermarkApplier);
        }

        // Validator
        System.out.println("\n--- Validating Documents ---");
        for (Document doc : documents) {
            doc.accept(validator);
        }
    }
}