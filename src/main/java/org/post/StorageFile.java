package org.post;

// Базовый класс для всех файлов
/*Причины абстрактности:
1.Запрет на создание «абстрактного» файла.
2.Каждый дочерний класс должен обязательно написать свою версию getDetails(),
чтобы метод printAll гарантированно мог вывести любую строку в таблицу.
3.Защита от случайного включения в массив.*/

public abstract class StorageFile {
    private String name;
    private long sizeInBytes;
    private String format;

    public StorageFile(String name, long sizeInBytes, String format) {
        setName(name);
        setSizeInBytes(sizeInBytes);
        setFormat(format);
    }

    public String getName() { return name; }
    public long getSizeInBytes() { return sizeInBytes; }
    public String getFormat() { return format; }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Имя файла не может быть пустым.");
        }
        this.name = name;
    }

    public void setSizeInBytes(long sizeInBytes) {
        if (sizeInBytes < 0) {
            throw new IllegalArgumentException("Размер файла не может быть отрицательным.");
        }
        this.sizeInBytes = sizeInBytes;
    }

    public void setFormat(String format) {
        if (format == null || format.trim().isEmpty()) {
            throw new IllegalArgumentException("Формат файла не может быть пустым.");
        }
        this.format = format;
    }

    // Метод для получения специфичных деталей конкретного типа файла
    public abstract String getDetails();

    // Статический метод для вывода массива файлов в виде таблицы
    public static void printAll(StorageFile[] files) {
        if (files == null || files.length == 0) {
            System.out.println("Список файлов пуст.");
            return;
        }

        String line = "+----------------------+--------------+--------------------------------------------------------------+";
        System.out.println(line);
        System.out.printf("| %-20s | %-12s | %-60s |%n", "File name", "Size", "Details");
        System.out.println(line);

        for (StorageFile file : files) {
            if (file != null) {
                System.out.printf("| %-20s | %-12d | %-60s |%n",
                        file.getName(),
                        file.getSizeInBytes(),
                        file.getDetails());
            }
        }
        System.out.println(line);
    }
}
