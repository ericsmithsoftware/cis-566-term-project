package output;

import contact.Contact;
import gui.frame.ResultsFrame;

import java.util.ArrayList;
import java.util.List;

public final class ScreenPrinter extends Printer {

    @Override
    public void outputContent(List<String> output) {
        ResultsFrame resultsFrame = ResultsFrame.getInstance();
        resultsFrame.addComponentsToPane();
        resultsFrame.getResultsText().setText(output.get(0));
        resultsFrame.getResultsText().setVisible(true);
    }

    @Override
    public List<String> formatOutput(List<Contact> contactList) {
        List<String> outputStrings = new ArrayList<>();
        if(null == contactList || contactList.isEmpty()){
            outputStrings.add("No contacts information found");
        }
        else {
            StringBuilder sb = new StringBuilder();
            for(Contact contact : contactList){
                sb.append(contact.printContact());
            }
            outputStrings.add(sb.toString());
        }

        return outputStrings;
    }
}