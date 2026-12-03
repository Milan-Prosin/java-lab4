package lecture8.slide09;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

interface FileAction {
    boolean processFile(BufferedReader reader) throws IOException;
}

public class FileActionDemo {
    public static void main(String[] args) throws IOException {
        FileAction fileReader = (reader) -> {
            int data = reader.read();
            return data != -1;
        };

        Path notEmpty = Files.createTempFile("students", ".txt");
        Files.writeString(notEmpty, "Ivan 85");
        Path empty = Files.createTempFile("empty", ".txt");

        try (BufferedReader reader = Files.newBufferedReader(notEmpty)) {
            System.out.println("Файл з даними: " + fileReader.processFile(reader));
        }
        try (BufferedReader reader = Files.newBufferedReader(empty)) {
            System.out.println("Порожній файл: " + fileReader.processFile(reader));
        }

        Files.delete(notEmpty);
        Files.delete(empty);
    }
}
