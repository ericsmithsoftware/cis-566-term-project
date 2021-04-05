package output;

import contact.Contact;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

public class ExcelPrinter extends Printer {

    @Override
    public List<String> formatOutput(List<Contact> contactList) {
        List<String> contactsCsvContent = new ArrayList<>();
        contactsCsvContent.add(formatHeader());
        if(null != contactList && !contactList.isEmpty()) {
            for (Contact contact : contactList) {
                contactsCsvContent.add(formatContact(contact));
            }
        }
        return contactsCsvContent;
    }

    @Override
    public void outputContent(List<String> outputStrings) {
        File csvOutputFile = new File("output.csv");
        PrintWriter writer;
        try {
            writer = new PrintWriter(csvOutputFile);
            outputStrings.forEach(writer::println);
            writer.close();
        } catch (FileNotFoundException e) {
            System.out.println("An error occurred outputting to csv, " + e.getMessage());
        }
    }

    private static String formatHeader() {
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

    private static String formatContact(Contact contact){
        StringBuilder sb = new StringBuilder();
        sb.append(escapeSpecialChars(contact.getName()))
            .append(",");
        sb.append(escapeSpecialChars(contact.getTitle()))
            .append(",");
        sb.append(escapeSpecialChars(contact.getCompany()))
            .append(",");
        sb.append(escapeSpecialChars(contact.getAddress()))
            .append(",");

        sb.append(addEscapedCommasToLists(contact.getPhoneNumbers()))
                .append(",");
        sb.append(addEscapedCommasToLists(contact.getFaxNumbers()))
                .append(",");
        sb.append(addEscapedCommasToLists(contact.getEmailAddresses()));

       /* StringBuilder phoneNumbers = new StringBuilder();
        List<String> phones = contact.getPhoneNumbers();
        for(int i = 0; i <= phones.size(); i++){
            String output = phones.get(i);
            if(i != phones.size()){
                output += ", ";
            }
            phoneNumbers.append(escapeSpecialChars(output));
        }
        sb.append(phoneNumbers).append(",");

        StringBuilder faxNumbers = new StringBuilder();
        List<String> faxes = contact.getFaxNumbers();
        for(int i = 0; i <= faxes.size(); i++){
            String output = faxes.get(i);
            if(i != faxes.size()){
                output += ", ";
            }
            faxNumbers.append(escapeSpecialChars(output));
        }
        sb.append(faxNumbers).append(",");

        StringBuilder emailAddresses = new StringBuilder();
        List<String> emails = contact.getFaxNumbers();
        for(int i = 0; i <= emails.size(); i++){
            String output = emails.get(i);
            if(i != emails.size()){
                output += ", ";
            }
            emailAddresses.append(escapeSpecialChars(output));
        }
        sb.append(emailAddresses).append(",");*/

        return sb.toString();
    }

    private static String addEscapedCommasToLists(List<String> inputData){
        StringBuilder sb = new StringBuilder();
        StringBuilder output = new StringBuilder();
        if(null != inputData && !inputData.isEmpty()){
            for(int i = 0; i < inputData.size(); i++){
                output.append(inputData.get(i));
                if(i != inputData.size()-1){
                    output.append(", ");
                }
            }
        }
        sb.append(escapeSpecialChars(output.toString()));
        return sb.toString();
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