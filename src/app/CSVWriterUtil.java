package app;

import java.io.FileWriter;
import java.util.List;

public class CSVWriterUtil {

    public static void writeToCSV(List<String[]> data) throws Exception {
        FileWriter writer = new FileWriter("products.csv");

        writer.append("Name,Price,Rating\n");

        for (String[] row : data) {
            writer.append(String.join(",", row));
            writer.append("\n");
        }

        writer.close();
    }
}
