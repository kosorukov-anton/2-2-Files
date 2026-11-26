package org.post;

// 3. Мультимедиа файлы (аудио и база для видео)
public class MultimediaFile extends StorageFile {
    private String description;
    private Duration duration;

    public MultimediaFile(String name, long sizeInBytes, String format, String description, Duration duration) {
        super(name, sizeInBytes, format);
        setDescription(description);
        setDuration(duration);
    }

    public String getDescription() { return description; }

    public void setDescription(String description) {
        if (description == null || description.trim().isEmpty()) {
            throw new IllegalArgumentException("Описание контента не может быть пустым.");
        }
        this.description = description;
    }

    public Duration getDuration() { return duration; }

    public void setDuration(Duration duration) {
        if (duration == null) {
            throw new IllegalArgumentException("Длительность не может быть null.");
        }
        this.duration = duration;
    }

    @Override
    public String getDetails() {
        return getFormat() + ", " + description + ", " + duration.toString();
    }
}
