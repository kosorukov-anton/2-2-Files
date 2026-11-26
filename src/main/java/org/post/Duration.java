package org.post;

// Класс для хранения длительности медиафайла в секундах
public class Duration {
    private int totalSeconds;

    public Duration(int totalSeconds) {
        setTotalSeconds(totalSeconds);
    }

    public int getTotalSeconds() { return totalSeconds; }

    public void setTotalSeconds(int totalSeconds) {
        if (totalSeconds < 0) {
            throw new IllegalArgumentException("Длительность не может быть отрицательной.");
        }
        this.totalSeconds = totalSeconds;
    }

    @Override
    public String toString() {
        int hours = totalSeconds / 3600;
        int minutes = (totalSeconds % 3600) / 60;
        int seconds = totalSeconds % 60;

        if (hours > 0) {
            return String.format("%02d:%02d:%02d", hours, minutes, seconds);
        }
        return String.format("%02d:%02d", minutes, seconds);
    }
}
