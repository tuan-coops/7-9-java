package io;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class IOFile {

    @SuppressWarnings("unchecked")
    public static <T> List<T> doc(String file) {
        List<T> list = new ArrayList<>();
        File f = new File(file);
        if (!f.exists()) return list;

        try (ObjectInputStream o = new ObjectInputStream(
                new FileInputStream(f))) {
            list = (List<T>) o.readObject();
        } catch (Exception e) {
            // có thể log hoặc thông báo ở view
            e.printStackTrace();
        }
        return list;
    }

    public static <T> void ghi(String file, List<T> list) throws IOException {
        try (ObjectOutputStream o = new ObjectOutputStream(
                new FileOutputStream(file))) {
            o.writeObject(list);
        }
    }
}
