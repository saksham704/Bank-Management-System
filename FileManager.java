import java.io.*;
import java.util.*;

public class FileManager {

    private static final String FILE_NAME = "accounts.dat";

    public static void save(Map<Integer, Account> accounts) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(accounts);
        } catch (IOException e) {
            System.out.println("Error saving data.");
        }
    }

    @SuppressWarnings("unchecked")
    public static Map<Integer, Account> load() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            return (Map<Integer, Account>) ois.readObject();
        } catch (Exception e) {
            return new HashMap<>();
        }
    }
}