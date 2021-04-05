package contact;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ContactListAggregator {

    private static ContactListAggregator instance;
    private final List<Contact> contactList = Collections.synchronizedList(new ArrayList<>());

    private ContactListAggregator(){ }

    public static ContactListAggregator getInstance(){
        if(null == instance){
            instance = new ContactListAggregator();
        }
        return instance;
    }

    public List<Contact> getContactList() {
        return contactList;
    }

    public void addToContactList(Contact contact) {
        contactList.add(contact);
    }
}