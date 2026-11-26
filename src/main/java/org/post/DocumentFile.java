package org.post;

// 1. Файлы документов
public class DocumentFile extends StorageFile {
    private int pageCount;

    public DocumentFile(String name, long sizeInBytes, String format, int pageCount) {
        super(name, sizeInBytes, format);
        setPageCount(pageCount);
    }

    public int getPageCount() { return pageCount; }

    public void setPageCount(int pageCount) {
        if (pageCount <= 0) {
            throw new IllegalArgumentException("Количество страниц должно быть больше нуля.");
        }
        this.pageCount = pageCount;
    }

    @Override
    public String getDetails() {
        return getFormat() + ", " + pageCount + " pages";
    }
}