package parser;

import org.jsoup.nodes.Document;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class PhoneParser extends AbstractParser {

    private static final String[] phoneKeywords = new String[]{
            "Phone:", "PHONE:", "phone:",
            "Ph:", "ph:", "PH:",
            "tel:", "Tel:", "TEL:"
    };

    private static final String expression1 = "(\\W((?i)(phone:|ph:|tel:)))+\\s+";
    private static final String expression2 = "\\d{3}+-\\d{3}+-\\d{4}";
    private static final String expression3 = "[(]{1}+\\d{3}+[)]{1}+\\040+\\d{3}+-\\d{4}";

    private static final Pattern pattern1 = Pattern.compile(expression1 + expression2);
    private static final Pattern pattern2 = Pattern.compile(expression2);
    private static final Pattern pattern3 = Pattern.compile(expression3);

    @Override
    public final List<String> parse(Document htmlDoc){
        String doc = htmlDoc.text();
        List<String> phoneNumbers = extractPhoneNumbersPrimaryWay(doc);
        if(phoneNumbers.isEmpty()){
            extractAnyPhoneNumberIfNoneAlreadyFound(pattern2, doc, phoneNumbers);
        }
        if(phoneNumbers.isEmpty()){
            extractAnyPhoneNumberIfNoneAlreadyFound(pattern3, doc, phoneNumbers);
        }

        return phoneNumbers;
    }

    private void extractAnyPhoneNumberIfNoneAlreadyFound(Pattern p, String htmlDoc, List<String> phoneNumbers) {
        Matcher matcher = p.matcher(htmlDoc);
        while (matcher.find()) {
            phoneNumbers.add(matcher.group());
        }
    }

    private List<String> extractPhoneNumbersPrimaryWay(String htmlDoc) {
        List<String> phoneNumbers = new ArrayList<>();
        Matcher matcher = pattern1.matcher(htmlDoc);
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