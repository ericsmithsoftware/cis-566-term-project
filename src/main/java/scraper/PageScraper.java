package scraper;

import contact.Contact;
import contact.ContactListAggregator;
import org.jsoup.Connection;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
import scraper.parse.AddressParser;
import scraper.parse.EmailParser;
import scraper.parse.FaxParser;
import scraper.parse.PhoneParser;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.RecursiveAction;

public class PageScraper extends RecursiveAction {

    private ConcurrentSiteScraper concurrentSiteScraper;
    private String rootUrl;
    private String url;
    private int currentDepth;
    private int maxDepth;

    public PageScraper(ConcurrentSiteScraper concurrentSiteScraper, String rootUrl,
                       String url, int currentDepth, int maxDepth){
        this.concurrentSiteScraper = concurrentSiteScraper;
        this.rootUrl = rootUrl;
        this.url = url;
        this.currentDepth = currentDepth;
        this.maxDepth = maxDepth;
    }

    @Override
    protected void compute() {

        if (!concurrentSiteScraper.hasVisited(url)) {
            try {
                List<RecursiveAction> subActions = new ArrayList<>();
                Document document = requestDocument(url);
                if(null != document){
                    //scrape all depth+1 level pages (if not already visited and within domain)
                    Elements elements = document.select("a[href]");
                    for(Element href : document.select("a[href]")){
                        String nextUrl = href.absUrl("href");
                        //only scrape if we haven't already visited this url
                        if(!concurrentSiteScraper.hasVisited(nextUrl) && currentDepth <= maxDepth) {
                            //only scrape if this is in the same original domain
                            if(nextUrl.contains(rootUrl)){
                                //create a substask that hungry worker threads can come and complete
                                PageScraper pageScraper =
                                    new PageScraper(concurrentSiteScraper, rootUrl, nextUrl, currentDepth+1, maxDepth);
                                subActions.add(pageScraper);
                            }
                        }
                    }
                }
                //add subactions for other workers to complete as they become idle
                invokeAll(subActions);
            } catch (Exception e) {
                System.out.println("Caught exception: " + e.getMessage());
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
                System.out.println(Thread.currentThread().getName() + " - Fetched webpage : " + url);
                concurrentSiteScraper.addVisitedLink(url);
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
}