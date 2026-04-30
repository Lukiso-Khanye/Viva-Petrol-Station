package application;

import java.io.*;
import java.nio.file.*;
import java.util.*;


public class UserStore {
    private static final Path FILE = Paths.get(System.getProperty("user.home"), "DICT222_users.txt");
    private static final Map<String, String[]> users = new HashMap<>();

    static {
        load();
        
        if (!users.containsKey("admin")) {
            users.put("admin", new String[] {"1234", "Administrator", "admin@example.com", "Toyota Corolla", "ADMIN123"});
            save();
        }
    }

    private static void load() {
        if (!Files.exists(FILE)) return;
        try (BufferedReader br = Files.newBufferedReader(FILE)) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",", -1);
                if (parts.length >= 6) {
                    users.put(parts[0], new String[] { parts[1], parts[2], parts[3], parts[4], parts[5] });
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static void save() {
        try {
            Files.createDirectories(FILE.getParent() == null ? Paths.get(".") : FILE.getParent());
            try (BufferedWriter bw = Files.newBufferedWriter(FILE, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING)) {
                for (Map.Entry<String, String[]> en : users.entrySet()) {
                    String u = en.getKey();
                    String[] v = en.getValue();
                    String line = String.join(",", u, v[0], v[1], v[2], v[3], v[4]);
                    bw.write(line);
                    bw.newLine();
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static synchronized boolean register(String username, String password, String fullname, String email, String carModel, String carReg) {
        if (username == null || username.isBlank() || users.containsKey(username)) return false;
        users.put(username, new String[] { password, fullname == null ? "" : fullname, email == null ? "" : email, carModel == null ? "" : carModel, carReg == null ? "" : carReg });
        save();
        return true;
    }

    public static synchronized boolean authenticate(String username, String password) {
        if (!users.containsKey(username)) return false;
        return users.get(username)[0].equals(password);
    }

    public static synchronized boolean resetPassword(String username, String newPassword) {
        if (!users.containsKey(username)) return false;
        String[] v = users.get(username);
        v[0] = newPassword;
        users.put(username, v);
        save();
        return true;
    }

    public static synchronized boolean exists(String username) {
        return users.containsKey(username);
    }

    public static synchronized String[] get(String username) {
        return users.get(username);
    }
}