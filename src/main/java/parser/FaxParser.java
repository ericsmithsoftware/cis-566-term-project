package parser;

import org.jsoup.nodes.Document;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class FaxParser extends AbstractParser {

    private static final String[] faxKeywords = {"Fax:", "fax:", "FAX:"};
    private static final String expression1 = "\\W((?i)(fax:))+\\s+";
    private static final String expression2 = "\\d{3}+-\\d{3}+-\\d{4}";


    private static final Pattern pattern = Pattern.compile(expression1 + expression2);

    @Override
    public final List<String> parse(Document htmlDoc){
        List<String> faxNumbers = new ArrayList<>();
        Matcher matcher = pattern.matcher(htmlDoc.text());
        while (matcher.find()) {
            faxNumbers.add(trimFaxLabel(matcher.group()));
        }
        return faxNumbers;
    }

    public String trimFaxLabel(String faxNumber){
        for(String fax : faxKeywords){
            faxNumber =  faxNumber.replace(fax, "");
        }
        return faxNumber.trim();
    }


}