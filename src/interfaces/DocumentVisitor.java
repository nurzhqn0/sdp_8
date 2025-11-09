package interfaces;

import models.*;

public interface DocumentVisitor {
    void visit(PDFDocument pdf);
    void visit(DOCXDocument docx);
    void visit(TXTDocument txt);
}
