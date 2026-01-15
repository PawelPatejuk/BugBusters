package memorizingtool;//Chapter 2

import java.io.*;
import java.util.ArrayList;
import java.util.LinkedList;
//One sunny morning, as Lily strolled by the village square, she noticed a...

/**
 * This class provides functionality for processing files in some way.
 * The FileProcessor class offers methods to read and write files.
 * <p>
 * With the FileProcessor class at our disposal, we can confidently work with files in this application.
 * It simplifies the process of reading, writing, and managing files, allowing us to focus on the actual logic of our programs.
 */
class FileReaderInteger {

    static LinkedList<Integer> list = new LinkedList<>();

    public LinkedList<Integer> read(String fileName) throws IOException {
        list.clear();

        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;
            while((line = br.readLine()) != null) {
                list.add(Integer.parseInt(line));
            }
        }

        return list;

    }

}

//peculiar shimmering object hidden behind a cluster of bushes. Intrigued, she cautiously...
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
    private final LinkedList<String> list = new LinkedList<>();

    public LinkedList<String> read(String fileName) throws IOException {
        list.clear();

        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = br.readLine()) != null) {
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

//approached the bushes and discovered a beautifully crafted silver key. The key...
class FileReaderBoolean {
    private final LinkedList<Boolean> list = new LinkedList<>();

    public LinkedList<Boolean> read(String fileName) throws IOException {
        list.clear();

        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;
            while((line = br.readLine()) != null) {
                list.add(Boolean.parseBoolean(line));
            }
        }

        return list;
    }
}

//gleamed in the sunlight, as if beckoning her to uncover its secrets.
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