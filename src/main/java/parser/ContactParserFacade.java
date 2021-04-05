package parser;

import contact.Contact;
import org.jsoup.nodes.Document;

public class ContactParserFacade {

    private AddressParser addressParser;
    private PhoneParser phoneParser;
    private FaxParser faxParser;
    private EmailParser emailParser;

    public ContactParserFacade(){
        this.addressParser = new AddressParser();
        this.phoneParser = new PhoneParser();
        this.faxParser = new FaxParser();
        this.emailParser = new EmailParser();
    }

    public Contact scrapeContact(String url, Document document) {
        Contact contact = new Contact(url);
        contact.setName(document.title());
        contact.setTitle(document.title());
        contact.setCompany(document.title());
        contact.setAddress(addressParser.getContactData(document).get(0));
        contact.setPhoneNumbers(phoneParser.getContactData(document));
        contact.setFaxNumbers(faxParser.getContactData(document));
        contact.setEmailAddresses(emailParser.getContactData(document));
        return contact;
    }
}