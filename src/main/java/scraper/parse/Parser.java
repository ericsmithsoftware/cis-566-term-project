package scraper.parse;

import java.util.List;

public abstract class Parser {

    public abstract List<String> parse(String htmlDoc);

    public final String printContactData(String htmlDoc, String dataType){
        StringBuilder sb = new StringBuilder();

        List<String> contactData = parse(htmlDoc);

        if(!contactData.isEmpty()){
            sb.append(dataType);
        }
        for(int i = 0; i < contactData.size(); i++){
            sb.append(contactData.get(i));
            if(i != contactData.size()-1){
                sb.append(", ");
            }
        }
        return sb.toString();
    }
}