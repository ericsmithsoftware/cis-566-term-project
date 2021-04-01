package scraper.parse;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public final class PhoneParser extends Parser {

    private static final String[] phoneKeywords = new String[]{
            "Phone:", "PHONE:", "phone:",
            "Ph:", "ph:", "PH:",
            "tel:", "Tel:", "TEL:"
    };

    private static final String firstPattern = "(\\W((?i)(phone:|ph:|tel:)))+\\s+";
    private static final String secondPattern = "\\d{3}+-\\d{3}+-\\d{4}";

    private static final Pattern p1 = Pattern.compile(firstPattern+secondPattern);
    private static final Pattern p2 = Pattern.compile(secondPattern);

    @Override
    public final List<String> parse(String htmlDoc){
        List<String> phoneNumbers = extractPhoneNumbersPrimaryWay(htmlDoc);
        if(phoneNumbers.isEmpty()){
            extractAnyPhoneNumberIfNoneAlreadyFound(htmlDoc, phoneNumbers);
        }

        //remove duplicates if any occurred twice in page
        if(!phoneNumbers.isEmpty()){
            phoneNumbers = phoneNumbers
                .stream()
                .distinct()
                .collect(Collectors.toList());
        }

        return phoneNumbers;
    }

    private void extractAnyPhoneNumberIfNoneAlreadyFound(String htmlDoc, List<String> phoneNumbers) {
        Matcher matcher = p2.matcher(htmlDoc);
        while (matcher.find()) {
            phoneNumbers.add(matcher.group());
        }
    }

    private List<String> extractPhoneNumbersPrimaryWay(String htmlDoc) {
        List<String> phoneNumbers = new ArrayList<>();
        Matcher matcher = p1.matcher(htmlDoc);
        while (matcher.find()) {
            phoneNumbers.add(trimPhoneLabel(matcher.group()));
        }
        return phoneNumbers;
    }

    public String trimPhoneLabel(String phoneNumber){
        for(String phoneLabel : phoneKeywords){
            phoneNumber =  phoneNumber.replace(phoneLabel, "");
        }
        return phoneNumber.trim();
    }
}