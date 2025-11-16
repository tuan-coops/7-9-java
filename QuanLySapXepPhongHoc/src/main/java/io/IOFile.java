package io;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class IOFile {

    @SuppressWarnings("unchecked")
    public static <T> List<T> read(String fname) {
        List<T> list = new ArrayList<>();
        File f = new File(fname);
        if (!f.exists()) return list;

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(f))) {
            Object obj = ois.readObject();
            if (obj instanceof List<?>) {
                list = (List<T>) obj;
            }
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Lỗi đọc file " + fname + ": " + e.getMessage());
        }
        return list;
    }

    public static <T> void write(String fname, List<T> list) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(fname))) {
            oos.writeObject(list);
        } catch (IOException e) {
            System.err.println("Lỗi ghi file " + fname + ": " + e.getMessage());
        }
    }
}
