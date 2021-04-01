package scraper.parse;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public final class FaxParser extends Parser {

    private static final String[] faxKeywords = {"Fax:", "fax:", "FAX:"};

    private static final String firstPattern = "\\W((?i)(fax:))+\\s+";
    private static final String secondPattern = "\\d{3}+-\\d{3}+-\\d{4}";

    private static final Pattern p = Pattern.compile(firstPattern+secondPattern);

    @Override
    public final List<String> parse(String htmlDoc){
        List<String> faxNumbers = new ArrayList<>();

        Matcher matcher = p.matcher(htmlDoc);
        while (matcher.find()) {
            faxNumbers.add(trimFaxLabel(matcher.group()));
        }

        //remove duplicates if any occurred twice in page
        if(!faxNumbers.isEmpty()){
            faxNumbers = faxNumbers
                .stream()
                .distinct()
                .collect(Collectors.toList());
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