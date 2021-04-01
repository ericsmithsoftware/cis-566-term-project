package scraper;

import scraper.parse.EmailParser;
import org.jsoup.Connection;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import scraper.parse.FaxParser;
import scraper.parse.PhoneParser;

import java.io.IOException;
import java.util.List;

public final class WebScraper {

    public static String scrape(List<String> urls) {

        StringBuilder sb = new StringBuilder();
        for (String url : urls) {
            url = url.trim();
            Document document = null;
            try {
                sb.append("Extracting from: ").append(url);
                Connection connection = Jsoup.connect(url);
                document = connection.get();
                if (connection.response().statusCode() == 200) {
                    if (document != null) {
                       sb.append("\nName: ").append(document.title());
                       sb.append("\nTitle: ").append(document.title());
                       sb.append("\nCompany: ").append(document.title());
                       sb.append("\nAddress: ").append(document.select("*.address").text());
                       sb.append(new PhoneParser().printContactData(document.text(), "\nPhone Number: "));
                       sb.append(new FaxParser().printContactData(document.text(), "\nFax: "));
                       sb.append(new EmailParser().printContactData(document.text(), "\nEmail Address: "));


                       sb.append("\n\n");
                    } else {
                       sb.append("\nhtml document is null");
                    }
                }
            } catch (IOException e) {
               sb.append("\nAn IOException occurred");
               System.out.println(e.getMessage());
            }
        }
        return sb.toString();
    }

}