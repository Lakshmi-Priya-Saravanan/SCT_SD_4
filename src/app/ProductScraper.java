package app;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.select.Elements;

import java.util.ArrayList;
import java.util.List;

public class ProductScraper {

    public List<String[]> extractProducts(String url) throws Exception {
        List<String[]> products = new ArrayList<>();

        Document doc = Jsoup.connect(url).get();

        Elements names = doc.select(".product-name");
        Elements prices = doc.select(".product-price");
        Elements ratings = doc.select(".product-rating");

        int count = Math.min(names.size(),
                Math.min(prices.size(), ratings.size()));

        for (int i = 0; i < count; i++) {
            products.add(new String[]{
                    names.get(i).text(),
                    prices.get(i).text(),
                    ratings.get(i).text()
            });
        }
        return products;
    }
}

