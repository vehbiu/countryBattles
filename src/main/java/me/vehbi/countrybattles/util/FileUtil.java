package me.vehbi.countrybattles.util;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

import org.json.JSONArray;
import org.json.JSONObject;


public final class FileUtil {
    public static boolean fileExists(String path) {
        return new File(path).exists();
    }
    public static String readFile(String path) {
        File file = new File(path);
        StringBuilder sb = new StringBuilder();
        try (Scanner scanner = new Scanner(file)) {
            while (scanner.hasNextLine()) {
                sb.append(scanner.nextLine());
            }
        } catch (FileNotFoundException ignored) {
        }
        return sb.toString();
    }

    public static JSONObject readFileJson(String path) {
        return new JSONObject(readFile(path));
    }
    public static JSONArray readAsJSONArray(String path) {
        return new JSONArray(readFile(path));
    }


}
