package co.edu.udistrital.ApiNominaMunoz.util;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.ObjectMapper;

public class StorageJSON {

    private static final ObjectMapper MAPPER = new ObjectMapper();

    public static <T> List<T> load(String filePath, Class<T> clazz) {
        try {
            File f = new File(filePath);
            if (!f.exists()) {
                // ensure folder exists
                f.getParentFile().mkdirs();
                Files.writeString(f.toPath(), "[]");
            }
            JavaType type = MAPPER.getTypeFactory().constructCollectionType(List.class, clazz);
            return MAPPER.readValue(f, type);
        } catch (IOException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public static <T> void save(String filePath, List<T> list) {
        try {
            File f = new File(filePath);
            if (!f.exists()) {
                f.getParentFile().mkdirs();
                f.createNewFile();
            }
            MAPPER.writerWithDefaultPrettyPrinter().writeValue(f, list);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
