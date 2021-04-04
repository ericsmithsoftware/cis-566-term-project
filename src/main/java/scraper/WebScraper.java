package scraper;

import contact.Contact;
import contact.ContactListAggregator;
import org.jsoup.Connection;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import scraper.parse.AddressParser;
import scraper.parse.EmailParser;
import scraper.parse.FaxParser;
import scraper.parse.PhoneParser;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public final class WebScraper implements Runnable {

    private String urlToScrape;
    private int maxDepth;
    private Thread thread;
    private List<String> visitedUrls = new ArrayList<>();
    private int ID;

    public WebScraper(String url, int maxDepth, int threadNum){
        this.urlToScrape = url;
        this.maxDepth = maxDepth;
        this.thread = new Thread(this);
        this.ID = threadNum;
        thread.start();
    }

    @Override
    public void run() {
        scrape(urlToScrape, 1);
    }

    private void scrape(String url, int currentDepth){
        if(currentDepth <= maxDepth && !visitedUrls.contains(url)){
            Document document = requestDocument(url);
            System.out.println("Thread: " + ID + " " +url + " - Current Depth: " + currentDepth);
            if(null != document){
                //scrape all depth+1 level pages (if not already visited and within domain)
                for(Element href : document.select("a[href]")){
                    String nextUrl = href.absUrl("href");
                    //only scrape if we haven't already visited this url
                    if(!visitedUrls.contains(nextUrl)) {
                        //only scrape if this is in the same original domain
                        if(nextUrl.contains(urlToScrape)){
                            scrape(nextUrl, 1+currentDepth);
                        }
                    }
                }
            }
        }
    }

    private Document requestDocument(String url){
        url = url.trim();
        Document document = null;
        try {
            Connection connection = Jsoup.connect(url);
            document = connection.get();
            if (200 == connection.response().statusCode()) {
                System.out.println("Thread: " + ID + " fetched webpage : " + url);
                visitedUrls.add(url);
                if (document != null) {
                    parseAndPopulateContacts(url, document);
                }
            }
        } catch (IOException e) {
            System.out.println("\nAn IOException occurred while visiting: " + url);
            System.out.println(e.getMessage());
        }
        return document;
    }

    private static void parseAndPopulateContacts(String url, Document document) {
        Contact contact = new Contact(url);
        contact.setName(document.title());
        contact.setTitle(document.title());
        contact.setCompany(document.title());
        contact.setAddress(new AddressParser().getContactData(document).get(0));
        contact.setPhoneNumbers(new PhoneParser().getContactData(document));
        contact.setFaxNumbers(new FaxParser().getContactData(document));
        contact.setEmailAddresses(new EmailParser().getContactData(document));
        ContactListAggregator.getInstance().addToContactList(contact);
    }

    public Thread getThread(){
        return thread;
    }
}