package scraper;

import contact.Contact;
import scraper.parse.AddressParser;
import scraper.parse.EmailParser;
import org.jsoup.Connection;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import scraper.parse.FaxParser;
import scraper.parse.PhoneParser;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public final class WebScraper {

    public static List<Contact> scrape(List<String> urls) {
        List<Contact> contacts = new ArrayList<>();
        for (String url : urls) {
            url = url.trim();
            Document document = null;
            try {
                Connection connection = Jsoup.connect(url);
                document = connection.get();
                if (connection.response().statusCode() == 200) {
                    if (document != null) {
                        parseAndPopulateContacts(contacts, url, document);
                    } else {
                        System.out.println("\nhtml document is null");
                    }
                }
            } catch (IOException e) {
               System.out.println("\nAn IOException occurred");
               System.out.println(e.getMessage());
            }
        }
        return contacts;
    }

    private static void parseAndPopulateContacts(List<Contact> contacts, String url, Document document) {


        Contact contact = new Contact(url);
        contact.setName(document.title());
        contact.setTitle(document.title());
        contact.setCompany(document.title());
        //contact.setAddress(document.select("*.address").text());
        contact.setAddress(new AddressParser().getContactData(document).get(0));
        contact.setPhoneNumbers(new PhoneParser().getContactData(document));
        contact.setFaxNumbers(new FaxParser().getContactData(document));
        contact.setEmailAddresses(new EmailParser().getContactData(document));
        contacts.add(contact);
    }

}