package contact;

import java.util.ArrayList;
import java.util.List;

public class Contact {
    private String url;
    private String name;
    private String title;
    private String company;
    private String address;
    private List<String> phoneNumbers;
    private List<String> faxNumbers;
    private List<String> emailAddresses;

    private Contact(){ }

    public Contact(String url){
        this.url = url;
        phoneNumbers = new ArrayList<>();
        faxNumbers = new ArrayList<>();
        emailAddresses = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getCompany() {
        return company;
    }

    public void setCompany(String company) {
        this.company = company;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public List<String> getPhoneNumbers() {
        return phoneNumbers;
    }

    public void setPhoneNumbers(List<String> phoneNumbers) {
        this.phoneNumbers.addAll(phoneNumbers);
    }

    public List<String> getFaxNumbers() {
        return faxNumbers;
    }

    public void setFaxNumbers(List<String> faxNumbers) {
        this.faxNumbers.addAll(faxNumbers);
    }

    public List<String> getEmailAddresses() {
        return emailAddresses;
    }

    public void setEmailAddresses(List<String> emailAddresses) {
        this.emailAddresses.addAll(emailAddresses);
    }

    public String printContact() {
        StringBuilder sb = new StringBuilder();
        sb.append("Extracting from: ").append(url);

        sb.append("\nName: ").append(name);
        sb.append("\nTitle: ").append(title);
        sb.append("\nCompany: ").append(company);
        sb.append("\nAddress: ").append(address);
        sb.append("\nPhone: ");
        for(int i = 0; i < phoneNumbers.size(); i++){
            sb.append(phoneNumbers.get(i));
            if(i != phoneNumbers.size()-1){
                sb.append(", ");
            }
        }
        sb.append("\nFax: ");
        for(int i = 0; i < faxNumbers.size(); i++){
            sb.append(faxNumbers.get(i));
            if(i != faxNumbers.size()-1){
                sb.append(", ");
            }
        }

        sb.append("\nEmail: ");
        for(int i = 0; i < emailAddresses.size(); i++){
            sb.append(emailAddresses.get(i));
            if(i != emailAddresses.size()-1){
                sb.append(", ");
            }
        }

        sb.append("\n\n");
        return sb.toString();
    }

}