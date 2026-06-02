package digitaldiary;

import java.io.BufferedWriter;
import java.io.BufferedReader;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * Handles file operations such as saving, loading, and deleting diary entries.
 */
public class FileHandler {
    private static final String FILE_NAME = "diaries_entries.txt";
    
    //Method saves a diary entry to the file.
    public static void saveEntry(String entry) {
        try(BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME, true))) {
            writer.write(entry);
            writer.newLine(); //// Move to the next line for the next entry
        } catch (IOException e) {
            // Handles any file writing errors
            e.printStackTrace();
        }
    }
    
    //Loads all diary entries from the file into a list.
    public static List<String> loadEntries() {
        List<String> entries = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = reader.readLine()) != null) {
                entries.add(line);
            }
        } catch (IOException e) {
            // Handles file reading errors
            e.printStackTrace();
        }
        return entries;
    }
    
    //Deletes a specific diary entry from the file.
    public static void deleteEntry(String entryToDelete) {
    List<String> entries = loadEntries(); 
    if (entries.remove(entryToDelete)) { // Only remove if it exists
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (String entry : entries) {
                writer.write(entry);
                writer.newLine(); // Ensure each entry is on a new line
            }
        } catch (IOException e) {
            // Handles errors when writing the updated entries back to the file
            e.printStackTrace();
        }
    } else {
        System.out.println("Entry not found: " + entryToDelete);
    }
    }
}