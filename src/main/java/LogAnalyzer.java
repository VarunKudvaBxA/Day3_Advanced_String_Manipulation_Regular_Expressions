import java.util.*;
import java.util.regex.*;
public class LogAnalyzer {
    public static void analyzeLogs(String[] logs) {
        String regex = "\\[(.*?)\\] \\[(.*?)\\].*?IP: (\\d+\\.\\d+\\.\\d+\\.\\d+)";
        Pattern pattern = Pattern.compile(regex);
        int errorCount = 0;
        Set<String> uniqueIPs = new HashSet<>();
        for (String log : logs) {
            Matcher matcher = pattern.matcher(log);
            if (matcher.find()) {
                String date = matcher.group(1);
                String level = matcher.group(2);
                String ip = matcher.group(3);
                if (level.equals("ERROR")) {
                    errorCount++;
                    uniqueIPs.add(ip);
                }}}
        System.out.println("Total ERROR logs: " + errorCount);
        System.out.println("Unique IPs: " + uniqueIPs);
    }
    public static void main(String[] args) {
        String[] logs = {
                "[2023-10-27 14:32:01] [ERROR] User login failed for IP: 192.168.0.155 - Timeout",
                "[2023-10-27 14:35:21] [INFO] User login success for IP: 192.168.0.100",
                "[2023-10-27 14:36:45] [ERROR] Payment failed for IP: 192.168.0.155"};
        analyzeLogs(logs);
    }}