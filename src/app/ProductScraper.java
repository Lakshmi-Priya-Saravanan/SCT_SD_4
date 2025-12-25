package app;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

import java.io.File;
import java.io.FileWriter;

public class ProductScraper {

    public static void extractProducts(String filePath) {

        try {
            File inputFile = new File(filePath);
            Document doc = Jsoup.parse(inputFile, "UTF-8");

            Elements products = doc.select(".product");

            FileWriter writer = new FileWriter("products.csv");
            writer.append("Name,Price,Rating\n");

            for (Element product : products) {
                String name = product.select(".name").text();
                String price = product.select(".price").text();
                String rating = product.select(".rating").text();

                writer.append(name).append(",");
                writer.append(price).append(",");
                writer.append(rating).append("\n");
            }

            writer.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}


