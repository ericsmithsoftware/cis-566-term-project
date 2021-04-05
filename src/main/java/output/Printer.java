package output;

import contact.Contact;
import contact.ContactListAggregator;

import java.util.List;

//Template Method
public abstract class Printer {

    public void print(){
        List<Contact> contactList = ContactListAggregator.getInstance().getContactList();
        List<String> outputStrings = formatOutput(contactList);
        outputContent(outputStrings);
    }

    public abstract List<String> formatOutput(List<Contact> contactList);
    public abstract void outputContent(List<String> outputStrings);

}