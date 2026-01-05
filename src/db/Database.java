package db;

import java.io.*;
import java.util.ArrayList;

public class Database {

    // Save a list to a file
    public static <T> void saveList(String filename, ArrayList<T> list) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename))) {
            oos.writeObject(list);
        } catch (IOException e) {
            System.err.println("Save error (" + filename + "): " + e.getMessage());
        }
    }

    // Load a list from a file
    @SuppressWarnings("unchecked")
    public static <T> ArrayList<T> loadList(String filename) {
        File f = new File(filename);
        if (!f.exists()) return new ArrayList<>();

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filename))) {
            Object obj = ois.readObject();
            return (ArrayList<T>) obj;
        } catch (Exception e) {
            System.err.println("Load error (" + filename + "): " + e.getMessage());
            return new ArrayList<>();
        }
    }
}
