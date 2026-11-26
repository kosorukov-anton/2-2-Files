package org.post;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        // 1. Массив со всеми типами файлов
        StorageFile[] allFiles = new StorageFile[] {
                new DocumentFile("j110-lab2-hiers.docx", 23212, "docx", 2),
                new ImageFile("spb-map.png", 1703527, "image", new Resolution(1024, 3072)),
                new MultimediaFile("06-PrettyGirl.mp3", 7893454, "audio", "Eric Clapton, Pretty Girl", new Duration(328)),
                new VideoFile("BackToTheFuture1.avi", 1470984192L, "video", "Back to the future I, 1985", new Duration(6488), new Resolution(640, 352))
        };

        System.out.println("Все файлы на накопителе:");
        StorageFile.printAll(allFiles);

        // 2. Массив на базе одного из дочерних типов (DocumentFile)
        DocumentFile[] documents = new DocumentFile[] {
                new DocumentFile("report_2026.pdf", 540120, "pdf", 15),
                new DocumentFile("contract.docx", 45100, "docx", 4)
        };

        System.out.println("\nТолько документы:");
        /*
         * ПОЧЕМУ ЭТО РАБОТАЕТ:
         * В Java массивы являются ковариантными (covariant). Это означает, что если класс
         * DocumentFile является подклассом StorageFile, то массив DocumentFile[] автоматически
         * считается подтипом массива StorageFile[].
         * Поскольку метод printAll только читает элементы из массива и вызывает их
         * полиморфные методы (getName, getSizeInBytes, getDetails), передача массива
         * дочернего типа полностью безопасна и поддерживается компилятором без приведения типов.
         */
        StorageFile.printAll(documents);
    }
}