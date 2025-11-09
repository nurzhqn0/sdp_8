package interfaces;

public interface Document {
    void accept(DocumentVisitor visitor);
    String getFileName();
    String getContent();
}
