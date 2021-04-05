package output;

import contact.Contact;
import contact.ContactListAggregator;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

public class ExcelPrinter extends Printer {

    private ExcelPrinter(){ }

    public static Printer getInstance(){
        if(null == instance){
            instance = new ExcelPrinter();
        }
        return instance;
    }

    @Override
    public void print() {
        List<Contact> contactList = ContactListAggregator.getInstance().getContactList();
        File csvOutputFile = new File("outputOld.csv");
        PrintWriter writer;
        try {
            writer = new PrintWriter(csvOutputFile);
            contactList.forEach(writer::println);
            writer.close();
        } catch (FileNotFoundException e) {
            System.out.println("An error occurred outputting to csv, " + e.getMessage());
        }
    }

    public void outputContacts(List<Contact> contactList, String filepath){
        if(null != contactList && !contactList.isEmpty()) {
            List<String> contactsCsvContent = new ArrayList<>();
            contactsCsvContent.add(printHeader());
            for (Contact contact : contactList) {
                contactsCsvContent.add(printContact(contact));
            }
            outputToCsv(contactsCsvContent, filepath);
        }
    }

    private void outputToCsv(List<String> contactsCsvContent, String filename) {

    }

    private static String printHeader() {
        StringBuilder sb = new StringBuilder();
        sb.append("Name,");
        sb.append("Title,");
        sb.append("Company,");
        sb.append("Address,");
        sb.append("Phone,");
        sb.append("Fax,");
        sb.append("Email");
        return sb.toString();
    }

    private static String printContact(Contact contact){
        StringBuilder sb = new StringBuilder();
        sb.append(escapeSpecialChars(contact.getName()))
            .append(",");
        sb.append(escapeSpecialChars(contact.getTitle()))
            .append(",");
        sb.append(escapeSpecialChars(contact.getCompany()))
            .append(",");
        sb.append(escapeSpecialChars(contact.getAddress()))
            .append(",");
        sb.append(escapeList(contact.getPhoneNumbers()))
            .append(",");
        sb.append(escapeList(contact.getFaxNumbers()))
            .append(",");
        sb.append(escapeList(contact.getEmailAddresses()));
        return sb.toString();
    }

    private static String escapeList(List<String> contactData){
        StringBuilder escapedList = new StringBuilder();
        for(String data : contactData){
            escapedList.append(escapeSpecialChars(data));
        }
        return escapedList.toString();
    }

    private static String escapeSpecialChars(String dataItem) {
        String escaped = dataItem;
        if (dataItem.contains("'")  || dataItem.contains("\"") || dataItem.contains(",")) {
            dataItem = dataItem.replace("\"", "\"\"");
            escaped = "\"" + dataItem + "\"";
        }
        return escaped;
    }
}