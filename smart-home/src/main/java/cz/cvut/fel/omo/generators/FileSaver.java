package cz.cvut.fel.omo.generators;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class FileSaver {

    public void saveToFile(String content, String filePath) {
        try {
            Files.write(Paths.get(filePath), content.getBytes());
            System.out.println("File saved to " + filePath);
        } catch (IOException e) {
            System.err.println("Error saving file: " + e.getMessage());
        }
    }
}