import java.util.regex.*;
public class LinkExtractor {
    public static void extractLinks(String html) {
        String regex = "<a\\s+[^>]*href=\"(.*?)\"";
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(html);
        while (matcher.find()) {
            System.out.println(matcher.group(1));
        }
    }
    public static void main(String[] args) {
        String html = "<a href=\"https://example.com\">Link</a>";
        extractLinks(html);
    }
}