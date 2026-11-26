package org.post;

// 4. Видеофайлы (наследуются от мультимедиа)
public class VideoFile extends MultimediaFile {
    private Resolution resolution;

    public VideoFile(String name, long sizeInBytes, String format, String description, Duration duration, Resolution resolution) {
        super(name, sizeInBytes, format, description, duration);
        setResolution(resolution);
    }

    public Resolution getResolution() { return resolution; }

    public void setResolution(Resolution resolution) {
        if (resolution == null) {
            throw new IllegalArgumentException("Разрешение видео не может быть null.");
        }
        this.resolution = resolution;
    }

    @Override
    public String getDetails() {
        return super.getDetails() + ", " + resolution.toString();
    }
}
