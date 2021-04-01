package scraper.parse;

import java.util.List;
import java.util.stream.Collectors;

public abstract class Parser {

    public abstract List<String> parse(String htmlDoc);

    public final String printContactData(String htmlDoc, String dataType){
        StringBuilder sb = new StringBuilder();

        List<String> contactData = parse(htmlDoc);
        contactData = removeDuplicates(contactData);

        if(!contactData.isEmpty()){
            sb.append(dataType);
            for(int i = 0; i < contactData.size(); i++){
                sb.append(contactData.get(i));
                if(i != contactData.size()-1){
                    sb.append(", ");
                }
            }
        }

        return sb.toString();
    }

    public final List<String> removeDuplicates(List<String> contactData){
        //remove duplicates if any occurred twice in page
        if(!contactData.isEmpty()){
            contactData = contactData
                    .stream()
                    .distinct()
                    .collect(Collectors.toList());
        }
        return contactData;
    }
}