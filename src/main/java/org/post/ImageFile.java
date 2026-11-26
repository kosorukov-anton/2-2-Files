package org.post;

// 2. Статические изображения
public class ImageFile extends StorageFile {
    private Resolution resolution;

    public ImageFile(String name, long sizeInBytes, String format, Resolution resolution) {
        super(name, sizeInBytes, format);
        setResolution(resolution);
    }

    public Resolution getResolution() { return resolution; }

    public void setResolution(Resolution resolution) {
        if (resolution == null) {
            throw new IllegalArgumentException("Разрешение не может быть null.");
        }
        this.resolution = resolution;
    }

    @Override
    public String getDetails() {
        return getFormat() + ", " + resolution.toString();
    }
}