package org.post;

// Класс для хранения размеров изображения (ширина x высота)
public class Resolution {
    private int width;
    private int height;

    public Resolution(int width, int height) {
        setWidth(width);
        setHeight(height);
    }

    public int getWidth() { return width; }

    public void setWidth(int width) {
        if (width <= 0) {
            throw new IllegalArgumentException("Ширина должна быть положительным числом.");
        }
        this.width = width;
    }

    public int getHeight() { return height; }

    public void setHeight(int height) {
        if (height <= 0) {
            throw new IllegalArgumentException("Высота должна быть положительным числом.");
        }
        this.height = height;
    }

    @Override
    public String toString() {
        return width + "x" + height;
    }
}
