package parser;

import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class AddressParser extends AbstractParser {

    //different permutations of street address regex
    //depending on format of address on page, different regex is needed to match
    private static final String streetExpr1 =  "\\d{1,6}\\040([A-Z]{1}[a-z]{1,}\\040[A-Z]{1}[a-z]{1,}";
    private static final String streetExpr2 = streetExpr1 + "\\040[A-Z]{1}[a-z]{1,}";
    private static final String streetExpr3 = streetExpr2 + "\\040[A-Z]{1}[a-z]{1,}\\040[A-Z]{1}[a-z]{1,}";
    private static final String streetExpr6 = streetExpr3 + "\\040[A-Z]{1}[a-z]{1,})";
    private static final String streetExpr4 = "\\d{1,6}\\040([A-Z]{1}\\.\\040[A-Z]{1}[a-z]{1,}\\040[A-Z]{1}[a-z]{1,})";
    private static final String streetExpr5 = "\\d{1,6}\\040([0-9]{1}\\040[A-Z]{1}[a-z]{1,}\\040[A-Z]{1}[a-z]{1,})";

    private static final Pattern streetMatcher1 = Pattern.compile(streetExpr1 + ")");
    private static final Pattern streetMatcher2 = Pattern.compile(streetExpr2 + ")");
    private static final Pattern streetMatcher3 = Pattern.compile(streetExpr3 + ")");
    private static final Pattern streetMatcher4 = Pattern.compile(streetExpr4);
    private static final Pattern streetMatcher5 = Pattern.compile(streetExpr5);
    private static final Pattern streetMatcher6 = Pattern.compile(streetExpr6);

    private static final String states = "(AL|AK|AS|AZ|AR|CA|CO|CT|DE|DC|FM|FL|GA|GU|HI|ID|IL|IN|IA|KS|KY|LA|ME|MH|MD|MA|MI|MN|MS|MO|MT|NE|NV|NH|NJ|NM|NY|NC|ND|MP|OH|OK|OR|PW|PA|PR|RI|SC|SD|TN|TX|UT|VT|VI|VA|WA|WV|WI|WY)";
    private static final String cityStateZipExpression = "((?:\\w)+),\\040" + states + "\\040(\\d{5})(-\\d{4})?";
    private static final Pattern cityStateZipMatcher = Pattern.compile(cityStateZipExpression);

    @Override
    public final List<String> parse(Document htmlDoc){
        List<String> addressList = new ArrayList<>();

        //get all elements with city/state/zip
        Elements elements = htmlDoc.body().getElementsMatchingText(cityStateZipMatcher);
        for(Element element : elements){
            extractAddress(htmlDoc.body(), element.text(), addressList);
            if(!addressList.isEmpty()){
                break;
            }
        }
        return addressList;
    }

    private void extractAddress(Element body, String htmlDoc, List<String> addressList) {
        String cityStateZip = patternMatch(htmlDoc, cityStateZipMatcher);
        String possibleStreetAddress = patternMatch(htmlDoc, streetMatcher4);

        String address = attemptMatchAndVerifyAddress(body, possibleStreetAddress, cityStateZip);

        if(null == address){
            possibleStreetAddress = patternMatch(htmlDoc, streetMatcher6);
            address = attemptMatchAndVerifyAddress(body, possibleStreetAddress, cityStateZip);
        }
        if(null == address){
            possibleStreetAddress = patternMatch(htmlDoc, streetMatcher5);
            address = attemptMatchAndVerifyAddress(body, possibleStreetAddress, cityStateZip);
        }
        if(null == address){
            //address = patternMatch(htmlDoc, streetMatcher1);
            possibleStreetAddress = patternMatch(htmlDoc, streetMatcher3);
            address = attemptMatchAndVerifyAddress(body, possibleStreetAddress, cityStateZip);
        }
        if(null == address){
            possibleStreetAddress = patternMatch(htmlDoc, streetMatcher2);
            address = attemptMatchAndVerifyAddress(body, possibleStreetAddress, cityStateZip);
        }
        if(null == address){
            possibleStreetAddress = patternMatch(htmlDoc, streetMatcher1);
            address = attemptMatchAndVerifyAddress(body, possibleStreetAddress, cityStateZip);
        }
        if(null != address){
            addressList.add(address);
        }
    }

    private String attemptMatchAndVerifyAddress(Element body, String possibleStreetAddress, String cityState){
        if(null != possibleStreetAddress && !possibleStreetAddress.isEmpty()){
            String addressWithComma = possibleStreetAddress + ", " + cityState;
            String addressWithoutComma = possibleStreetAddress + " " + cityState;
            boolean isValidCheck1 = checkIfAddressAppearsInPage(body, addressWithComma);
            boolean isValidCheck2 = checkIfAddressAppearsInPage(body, addressWithoutComma);
            if(isValidCheck1 || isValidCheck2){
                return addressWithComma;
            }
        }
        return null;
    }

    private boolean checkIfAddressAppearsInPage(Element body, String address){
        Elements elements = body.getElementsContainingText(address);
        return !elements.isEmpty();
    }

    private String patternMatch(String htmlDoc, Pattern pattern) {
        Matcher matcher = pattern.matcher(htmlDoc);
        return matcher.find() ? matcher.group() : "";
    }
}