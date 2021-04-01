package scraper.parse;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class EmailParser extends Parser {

    private static final Pattern p = Pattern.compile("\\S+@\\w+\\.{1}\\w+");

    @Override
    public final List<String> parse(String htmlDoc){
        List<String> emails = new ArrayList<>();

        Matcher matcher = p.matcher(htmlDoc);
        while (matcher.find()) {
            emails.add(matcher.group());
        }
        return emails;
    }

}