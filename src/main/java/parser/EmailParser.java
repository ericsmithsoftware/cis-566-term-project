package parser;

import org.jsoup.nodes.Document;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
public final class EmailParser extends AbstractParser {

    private static final Pattern pattern = Pattern.compile("\\S+@\\w+\\.{1}\\w+");

    @Override
    public final List<String> parse(Document htmlDoc){
        List<String> emails = new ArrayList<>();
        Matcher matcher = pattern.matcher(htmlDoc.text());
        while (matcher.find()) {
            emails.add(matcher.group());
        }
        return emails;
    }
}