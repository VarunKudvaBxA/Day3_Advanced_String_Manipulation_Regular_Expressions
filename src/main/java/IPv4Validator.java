import java.util.regex.*;
public class IPv4Validator {
    public static boolean isValidIP(String ip) {
        String num = "(25[0-5]|2[0-4]\\d|1\\d\\d|[1-9]?\\d)";
        String regex = "^(" + num + "\\.){3}" + num + "$";
        return Pattern.matches(regex, ip);
    }
    public static void main(String[] args) {
        System.out.println(isValidIP("192.168.1.1"));
    }
}