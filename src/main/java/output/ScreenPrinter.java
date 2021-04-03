package output;

import contact.Contact;

import java.util.List;

public final class ScreenPrinter {

    public static final String outputContacts(List<Contact> contactList){
        if(null == contactList || contactList.isEmpty()){
            return "No contacts information found";
        }
        StringBuilder sb = new StringBuilder();
        for(Contact contact : contactList){
            sb.append(contact.printContact());
        }
        return sb.toString();
    }
}