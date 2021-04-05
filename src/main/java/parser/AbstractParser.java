package parser;

import org.jsoup.nodes.Document;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public abstract class AbstractParser {

    public abstract List<String> parse(Document htmlDoc);

    public final List<String> getContactData(Document htmlDoc){
        List<String> contactData = new ArrayList<>(parse(htmlDoc));
        if(!contactData.isEmpty()){
            contactData = removeDuplicates(contactData);
        }else{
            contactData.add("");
        }
        return contactData;
    }

    private List<String> removeDuplicates(List<String> contactData){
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