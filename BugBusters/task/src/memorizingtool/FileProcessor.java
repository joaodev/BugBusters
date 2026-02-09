package memorizingtool; // Chapter 2

import java.io.BufferedReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
// One sunny morning, as Lily strolled by the village square, she noticed a...

/**
 * This class provides functionality for processing files in some way.
 * The FileProcessor class offers methods to read and write files.
 *
 * With the FileProcessor class at our disposal, we can confidently work with files in this application.
 * It simplifies the process of reading, writing, and managing files, allowing us to focus on the actual logic of our programs.
 */
class FileReaderInteger {
    public ArrayList<Integer> read(String fileName) throws IOException {
        ArrayList<Integer> list = new ArrayList<>();
        try (BufferedReader reader = Files.newBufferedReader(Paths.get(fileName), StandardCharsets.UTF_8)) {
            String line;
            while ((line = reader.readLine()) != null) {
                list.add(Integer.parseInt(line));
            }
        }
        return list;
    }
}

// peculiar shimmering object hidden behind a cluster of bushes. Intrigued, she cautiously...
class FileWriterInteger {
    public void write(String fileName, ArrayList<Integer> data) throws IOException {
        FileWriter fileWriter = new FileWriter(fileName);
        PrintWriter printWriter = new PrintWriter(fileWriter);
        for (Integer i : data) {
            printWriter.println(i);
        }
        printWriter.close();
    }
}

class FileReaderWords {
    public ArrayList<String> read(String fileName) throws IOException {
        ArrayList<String> list = new ArrayList<>();
        try (BufferedReader reader = Files.newBufferedReader(Paths.get(fileName), StandardCharsets.UTF_8)) {
            String line;
            while ((line = reader.readLine()) != null) {
                list.add(line);
            }
        }
        return list;
    }
}

class FileWriterWords {
    public void write(String fileName, ArrayList<String> data) throws IOException {
        FileWriter fileWriter = new FileWriter(fileName);
        PrintWriter printWriter = new PrintWriter(fileWriter);
        for (String i : data) {
            printWriter.println(i);
        }
        printWriter.close();
    }
}

// approached the bushes and discovered a beautifully crafted silver key. The key...
class FileReaderBoolean {
    public ArrayList<Boolean> read(String fileName) throws IOException {
        ArrayList<Boolean> list = new ArrayList<>();
        try (BufferedReader reader = Files.newBufferedReader(Paths.get(fileName), StandardCharsets.UTF_8)) {
            String line;
            while ((line = reader.readLine()) != null) {
                list.add(Boolean.parseBoolean(line));
            }
        }
        return list;
    }
}

// gleamed in the sunlight, as if beckoning her to uncover its secrets.
class FileWriterBoolean {
    public void write(String fileName, ArrayList<Boolean> data) throws IOException {
        FileWriter fileWriter = new FileWriter(fileName);
        PrintWriter printWriter = new PrintWriter(fileWriter);
        for (Boolean i : data) {
            printWriter.println(i);
        }
        printWriter.close();
    }
}
