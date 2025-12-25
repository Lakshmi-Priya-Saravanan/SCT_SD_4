package app;

import java.io.FileWriter;
import java.util.List;

public class CSVWriterUtil {

    public static void writeToCSV(List<String[]> data, String fileName) {
        try (FileWriter writer = new FileWriter(fileName)) {
            for (String[] row : data) {
                writer.append(String.join(",", row));
                writer.append("\n");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}


