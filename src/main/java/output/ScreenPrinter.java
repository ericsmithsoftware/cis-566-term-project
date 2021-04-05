package output;

import contact.Contact;
import contact.ContactListAggregator;
import gui.frame.ResultsFrame;

import java.util.List;

public final class ScreenPrinter extends Printer {

    @Override
    public void print() {
        List<Contact> contactList = ContactListAggregator.getInstance().getContactList();
        String output = formatOutput(contactList);

        ResultsFrame resultsFrame = ResultsFrame.getInstance();
        resultsFrame.addComponentsToPane();
        resultsFrame.getResultsText().setText(output);
        resultsFrame.getResultsText().setVisible(true);
    }

    private String formatOutput(List<Contact> contactList) {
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