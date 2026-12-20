package com.expensetracker.service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class FileLab {

    public static void inspect(String fileName) throws IOException {
        Path path = Path.of(fileName);

        System.out.println("Exists: " + Files.exists(path));
        System.out.println("Readable: " + Files.isReadable(path));
        System.out.println("Writable: " + Files.isWritable(path));
        System.out.println("Regular file: " + Files.isRegularFile(path));

        if (Files.exists(path) && Files.isRegularFile(path)) {
            System.out.println("Size: " + Files.size(path) + " bytes");

            String content = Files.readString(path);
            System.out.println("Content:\n" + content);

            long lines = content.lines().count();
            long words = content.trim().isEmpty()
                ? 0 : content.trim().split("\\s+").length;

            System.out.println("Line count: " + lines);
            System.out.println("Word count: " + words);
        }
    }

    public static void main(String[] args) throws IOException {
        System.out.println("===== FILE HANDLING LAB =====");

        Path folder = Path.of("data");
        Files.createDirectories(folder);

        Path sample = folder.resolve("sample.txt");

        if (!Files.exists(sample)) {
            Files.writeString(sample,
                "Personal Expense Tracker\nJava File Handling\nAdvanced Programming Lab");
        }

        inspect(sample.toString());

        System.out.println("===== FILE LAB COMPLETED =====");
    }
}